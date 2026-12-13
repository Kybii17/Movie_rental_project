# Module: TMDB
*External REST API Client Layer*

---

## Overview
The `tmdb` module acts as an external REST client integrating with **The Movie Database (TMDb)** API. It queries TMDb endpoints over HTTP, parses the JSON responses, and aggregates movie metadata (title, release year, genres, poster URL) along with full cast and actor biographical details into structured DTOs.

## Architecture & Class Diagram

<div align="center">
  <img src="assets/tmdb_diagram.svg" alt="TMDB Module Class Diagram" width="100%">
</div>

## Key Components

- `MovieInformationClient`: The client interface defining the contract for retrieving movie details by title (`findMovieInformation`).
- `MovieInformationClientFactory`: A singleton factory responsible for instantiating and providing a shared `MovieInformationClient` instance.
- `TMDbClientImpl`: The concrete implementation using Java's `HttpClient` and Jackson's `ObjectMapper`. It loads the `TMDB_API_KEY` from the `.env` file and combines multiple TMDb API calls (movie search, genre list, movie credits, and person details).
- `MovieInfoDto` & `CharacterDto`: Data Transfer Objects encapsulating the retrieved movie metadata and cast biographical information.
- `MovieInfoNotFoundException`: Checked exception thrown when a movie cannot be found or when the requested title is invalid.
- `ObjectMapperFactory`: Utility factory providing a shared singleton instance of Jackson's `ObjectMapper`.

## Package Structure

```text
tmdb/
├── src/main/
│   └── java/fr/univangers/kml/
│       ├── MovieInformationClient.java           # Client interface contract
│       ├── MovieInformationClientFactory.java    # Singleton factory for the client
│       ├── dto/
│       │   ├── MovieInfoDto.java                 # Movie metadata DTO
│       │   └── CharacterDto.java                 # Cast & actor biography DTO
│       ├── exceptions/
│       │   └── MovieInfoNotFoundException.java   # Checked exception for missing movies
│       ├── rest/json/
│       │   └── TMDbClientImpl.java               # TMDb REST API implementation
│       └── utils/exceptions/
│           ├── ObjectMapperFactory.java          # Shared Jackson ObjectMapper factory
│           └── ParsingException.java             # Unchecked parsing exception
└── build.gradle
```

## Dependencies

- No internal project module dependencies (consumed by the `virtual` module).
- Uses **Jackson Databind** (`ObjectMapper`, `JsonNode`) for JSON parsing.
- Uses **dotenv-java** to load the `TMDB_API_KEY` environment variable from the root `.env` file.
- Relies on Java 17's built-in `java.net.http.HttpClient` for REST calls.