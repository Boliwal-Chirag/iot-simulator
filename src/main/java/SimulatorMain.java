import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SimulatorMain {
    public static void main(String[] args) {

        String apiUrl = "http://localhost:8082/api/sensor/data";
        ExecutorService executorService = Executors.newFixedThreadPool(1);

        executorService.submit(new SensorThread("SENS-BOT-002", apiUrl, AttackMode.VOLUMETRIC_DDOS));

    }
}