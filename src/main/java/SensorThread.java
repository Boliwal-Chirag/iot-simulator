import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;
import java.util.Random;

public class SensorThread implements Runnable {

    private final String sensorId;
    private final String apiUrl;
    private final AttackMode mode;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final Random random;


    public SensorThread(String sensorId, String apiUrl, AttackMode mode) {
        this.sensorId = sensorId;
        this.mode = mode;
        this.apiUrl = apiUrl;
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
        this.random = new Random();
    }

    @Override
    public void run(){
        System.out.println("Sensor Initialized " + sensorId + " with Mode: " + mode);

        while (!Thread.currentThread().isInterrupted()) {
            try {

                int sleepInterval = (mode == AttackMode.VOLUMETRIC_DDOS) ? 10 : 1000;

                String jsonPayload = buildJsonPayload();
                

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(apiUrl))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                        .build();

                HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

                if (response.statusCode() == 200 || response.statusCode() == 202 || response.statusCode() == 201) {
                    System.out.println("SUCCESS: " + sensorId + " payload delivered. Status: " + response.statusCode());
                } else if (response.statusCode() == 403 || response.statusCode() == 429) {
                    System.out.println("BLOCKED! sensor " + sensorId + " hit the rate limiter");
                } else {
                    System.out.println("ERROR: " + sensorId + " failed with status " + response.statusCode() + " - " + response.body());
                }
                
                Thread.sleep(sleepInterval);
            } catch(InterruptedException e) {
                System.out.println("Sensor " + sensorId + " shutting down.");
                Thread.currentThread().interrupt();
            } catch (Exception e) {
                System.err.println("Network Error on " + sensorId + ": " + e.getMessage());
            }
        }
    }

    String buildJsonPayload() {
        ObjectNode node = objectMapper.createObjectNode();
        String currentSensorId = (mode == AttackMode.SPOOFED_SENSOR) ? "SENS-999-FAKE" : sensorId;
        node.put("sensorId", currentSensorId);
        
        node.put("timestamp", Instant.now().toEpochMilli());
        node.put("sensorType", "TEMPERATURE");

        ObjectNode locationNode = objectMapper.createObjectNode();
        locationNode.put("lat", 34.05+ random.nextDouble());
        locationNode.put("lon", -118.24 + random.nextDouble());
        node.set("location", locationNode);
        
        ObjectNode dataNode = objectMapper.createObjectNode();
        dataNode.put("temperature", 20.0 + random.nextDouble() * 10);
        dataNode.put("humidity", 40.0 + random.nextDouble() * 20);
        dataNode.put("batteryLevel", random.nextInt(100));
        node.set("data", dataNode);
        
        if (mode == AttackMode.DATA_EXFILTRATION) {
            node.put("exfiltrationPayload", "X".repeat(5 * 1024 * 1024));
        }

        try {
            String json = objectMapper.writeValueAsString(node);
            if (mode == AttackMode.MALFORMED_DATA) {
                return json.substring(0, json.length() - 5);
            }
            return json;

        } catch(Exception e) {
            return "{}";
        }
    }
}