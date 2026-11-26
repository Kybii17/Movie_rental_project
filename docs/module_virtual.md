# Module: Virtual
*RESTful Aggregation & Mashup Façade Layer*

---

## Overview
The `virtual` module acts as a RESTful web service and mashup façade built with Spring Boot. It exposes a unified HTTP/JSON endpoint (`GET /movies`) that aggregates user-specific viewing records from the `thrift` RPC service with public movie metadata (genres, poster URL, and cast details) retrieved from the `tmdb` REST client.

## Architecture & Class Diagram

<div align="center">
  <img src="assets/virtual_diagram.svg" alt="Virtual Module Class Diagram" width="100%">
</div>

## Key Components

- `VirtualMovieInformationService`: The service interface defining the contract for retrieving aggregated movie information (`findMovie`).
- `VirtualMovieInformationServiceImpl`: The Spring Boot `@RestController` and servlet initializer. It orchestrates calls to the Thrift RPC client (`MovieService.Client`) and the TMDb client (`MovieInformationClientFactory`), and maps domain/RPC exceptions into HTTP status codes (`404 Not Found`).
- `ServicesDtoToVirtualServiceMovieDTO`: A mapper utility responsible for merging a Thrift `MovieDto` and a TMDb `MovieInfoDto` into a unified `VirtualServiceMovieDto` (including score normalization).
- `VirtualServiceMovieDto`: The composite Data Transfer Object serialized as JSON and returned to REST clients.

## Package Structure

```text
virtual/
├── src/main/
│   └── java/fr/univangers/kml/
│       ├── VirtualMovieInformationService.java       # Service interface contract
│       ├── VirtualMovieInformationServiceImpl.java   # Spring Boot REST controller & exception handlers
│       ├── ServicesDtoToVirtualServiceMovieDTO.java  # Mapper merging Thrift and TMDb DTOs
│       └── dto/
│           └── VirtualServiceMovieDto.java           # Aggregated response DTO
└── build.gradle
```
## Dependencies
- Requires the thrift module to query personal movie records via MovieService.Client over HTTP RPC.
- Requires the tmdb module (MovieInformationClientFactory) to fetch external movie and cast metadata.
- Built on spring-boot-starter-web and deployed via Gretty (farmRun).
---