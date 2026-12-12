# Module: Client
*Interactive Command-Line Interface Layer*

---

## Overview
The `client` module provides an interactive Command-Line Interface allowing users to interact with the distributed movie system. It decouples user input handling from network communication by combining the **Command** pattern (for CLI command parsing and execution) with a **Facade** pattern (`MovieSystemFacade`) that hides the routing between the REST `VirtualMovieInformationService` and the Apache Thrift `ThriftMovieService`.

## Architecture & Class Diagram

<div align="center">
  <img src="assets/client_diagram.svg" alt="Client Module Class Diagram" width="100%">
</div>

## Key Components

- `Main`: Application entry point running the interactive console loop and delegating raw user input to `CommandManager`.
- `CommandManager`: Registers available CLI commands (`help`, `exit`, `fmi`, `add_movie`), parses user input (including double-quoted arguments), and dispatches execution.
- `ICommand`, `FindMovieInformationCommand`, & `AddMovieCommand`: Implementation of the Command pattern. Each command validates CLI arguments, delegates business calls to `MovieSystemFacade`, and formats console output (using Jackson to pretty-print JSON movie details).
- `MovieSystemFacade`: Singleton facade providing a unified entry point to the backend services. It validates `ClientMovieDto` business rules (required fields, date format `yyyy-MM-dd`, rating range `0-10`) and routes queries to REST and additions to Thrift.
- `ClientVirtualMovieService`, `ClientVirtualMovieServiceFactory`, & `RestClientVirtualMovieService`: REST client layer using Java's `HttpClient` to query `VirtualMovieInformationService` (`GET /virtual/movies?title=...`) and map HTTP status codes to exceptions.
- `ClientThriftMovieService` & `ThriftClientMovieServiceImpl`: Apache Thrift RPC client layer converting `ClientMovieDto` into the generated Thrift `MovieDto` and invoking `addMovie` over `THttpClient` (`http://localhost:8080/thrift/movies`).
- `ClientMovieDto`: Client-side Data Transfer Object decoupling the CLI from backend DTOs.
- `InvalidCommandException`: Checked exception thrown when an unrecognized command prefix is entered.

## Available Commands

| Command | Usage | Description |
| :--- | :--- | :--- |
| `fmi` | `fmi <title>` | Searches for aggregated movie details (local + TMDB) via the Virtual REST Service. Use quotes for multi-word titles (e.g., `fmi "The Matrix"`). |
| `add_movie` | `add_movie <title> <year> [<visualisation_date> <points>]` | Adds or updates a movie directly in the Thrift Service. Viewing date (`yyyy-MM-dd`) and rating (`0-10`) are optional but must be provided together. |
| `help` | `help` | Displays the list of available commands and their syntax. |
| `exit` | `exit` | Exits the CLI application. |

## Package Structure

```text
client/
├── src/main/
│   └── java/fr/univangers/kml/
│       ├── Main.java                             # CLI application entry point
│       ├── CommandManager.java                   # Command registry & input parser
│       ├── MovieSystemFacade.java                # Singleton facade routing REST & Thrift calls
│       ├── ClientVirtualMovieService.java        # REST client interface
│       ├── ClientVirtualMovieServiceFactory.java # Reflection-based factory for REST client
│       ├── RestClientVirtualMovieService.java    # HTTP REST client implementation
│       ├── ClientThriftMovieService.java         # Thrift client interface
│       ├── ThriftClientMovieServiceImpl.java     # Apache Thrift RPC client implementation
│       ├── commands/
│       │   ├── ICommand.java                     # Command interface
│       │   ├── FindMovieInformationCommand.java  # 'fmi' command & JSON console formatter
│       │   └── AddMovieCommand.java              # 'add_movie' command & argument parser
│       ├── dto/
│       │   └── ClientMovieDto.java               # Client-side movie DTO
│       └── exceptions/
│           ├── InvalidCommandException.java      # Checked exception for unknown commands
│           └── ObjectMapperFactory.java          # Shared Jackson ObjectMapper factory
└── build.gradle