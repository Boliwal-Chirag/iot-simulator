# Distributed IoT Intrusion Detection System using PBFT Blockchain

![Java 17](https://img.shields.io/badge/Java-17-orange.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-green.svg)
![Maven](https://img.shields.io/badge/Maven-build-blue.svg)

## 📌 Overview

The **Distributed IoT Intrusion Detection System (IDS)** is a decentralized, peer-to-peer network of API Gateways designed to secure IoT edge devices against malicious activities such as Volumetric DDoS and Data Exfiltration. 

To overcome the limitations of centralized IDS—such as single points of failure and scalability bottlenecks—this project leverages a custom **Permissioned Blockchain** backed by the **Practical Byzantine Fault Tolerance (PBFT)** consensus algorithm. This ensures that threat intelligence is tamper-evident, fault-tolerant, and rapidly propagated across the network.

## ✨ Key Features

- **Decentralized Threat Detection**: Distributed API Gateways use token-bucket rate limiting to detect anomalies in real-time.
- **PBFT Consensus Mechanism**: Reaches agreement on threat intelligence across the P2P network, tolerating up to *f* malicious or failed nodes in a *3f+1* network.
- **Cryptographic Security**: Packages threat data into blocks secured by Merkle Trees and RSA-2048 digital signatures.
- **Gossip Protocol**: Efficient network-wide propagation of threat intelligence without a central coordinator.
- **IoT Sensor & Attack Simulator**: Built-in multithreaded testing tool to generate realistic telemetry and inject structured adversarial traffic (DDoS, Spoofed Identities, Malformed Payloads) at scale.

## 🛠️ Technology Stack

- **Core Language**: Java 17
- **Build Tool**: Maven
- **Cryptography**: RSA-2048, SHA-256 (Merkle Trees)
- **Networking**: Custom Gossip Protocol
- **Architecture**: Distributed P2P Gateway Network

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 17 or higher
- Apache Maven

### Build & Run

1. **Clone the repository** (if you haven't already):
   ```bash
   git clone https://github.com/yourusername/iot-simulator.git
   cd iot-simulator
   ```

2. **Build the project**:
   ```bash
   mvn clean install
   ```

3. **Run the Simulator/Gateway**:
   ```bash
   mvn exec:java -Dexec.mainClass="SimulatorMain"
   ```

## 🏗️ Architecture

The system operates without relying on external heavy blockchain frameworks (like Hyperledger or Ethereum). When an edge device behaves maliciously:
1. The receiving gateway flags the anomaly.
2. The threat data is structured into a cryptographic block.
3. The block is gossiped to all other gateways.
4. Gateways run the PBFT consensus algorithm.
5. Once a quorum is reached, the block is committed to the shared ledger.

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).
