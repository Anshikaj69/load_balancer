# Core-Systems: The Java Load Balancer

A "from-scratch" implementation of a Layer 7 Load Balancer using Java Sockets. This project explores low-level networking, HTTP protocol parsing, and bi-directional data piping.

## 🚀 Progress
- [x] **Day 1-2:** Single-threaded HTTP server and basic request handling.
- [x] **Day 3:** Bi-Directional Proxying (Browser <-> Proxy <-> Backend).
- [ ] **Day 4:** Path-based Routing (The "Director" Logic).

## 🛠 Project Architecture
The system consists of two primary components running in isolation:

1. **The Proxy (Load Balancer):** Listens on port `8080`, accepts browser connections, and forwards them to the appropriate backend.
2. **The Backend:** A pool of worker servers (starting at port `8081`) that process requests and return responses.

## 📖 How it Works (Day 3 Implementation)
The Proxy server now performs a **"Handshake Bridge"**:
1. Receives a request from the Browser.
2. Opens a new `Socket` connection to `localhost:8081`.
3. Pipes the request data to the Backend.
4. Captures the Backend's response and pipes it back to the original Browser socket.

## 🚦 Running the System
1. **Start the Backend:**
   `java SimpleServer.java 8081`
2. **Start the Proxy:**
   `java LoadBalancer.java 8080`
3. **Visit:** `http://localhost:8080`