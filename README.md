# Load Balancer from Scratch (Java)

## Goal
Building a load balancer from scratch starting from raw TCP sockets.

## Current Progress
- Basic HTTP server using ServerSocket
- Request parsing (GET /path)
- Routing (/ and /secret)
- Handling browser quirks (favicon, headers)

## Next Steps
- Multiple backend servers
- Round robin load balancing
- Health checks
- Concurrency (multi-threading)