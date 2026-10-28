<div align="center">

# Movie Rental Project

![License MIT](https://img.shields.io/badge/License-MIT-blue)
![Java 17](https://img.shields.io/badge/Java-17-007396?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?logo=springboot&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-8.14-02303A?logo=gradle&logoColor=white)
![Apache Thrift](https://img.shields.io/badge/Apache%20Thrift-RPC-D22128?logo=apache)

A distributed multi-module application managing movie rentals built with Java, Spring Boot, Apache Thrift, and Gradle.

</div>

> [!IMPORTANT]
> **Context:** This project was developed as part of the Distributed Software Architecture course in the Master 2 program at University of Angers.

## Current Features

* **Add** a new movie to the in-memory catalog.
* **Search** for a movie by its title.

> [!NOTE]
> Other advanced operations are out of the scope of the current implementation.

## Modules Overview

| Module | Description |
| :--- | :--- |
| [**Model**](docs/module_model.md) | In-memory domain logic and data storage. |
| [**Thrift**](docs/module_thrift.md) | RPC Web Service bridging the model and network clients. |
| [**Virtual**](docs/module_virtual.md) | RESTful Web Service exposing movie information. |
| [**TMDB**](docs/module_tmdb.md) | Client integrating with The Movie Database API. |
| [**Client**](docs/module_client.md) | Interactive Command-Line Interface (CLI) to query and manage movies. |

## Dependency Graph

Here is the flow of dependencies across the system.
* **Solid lines** represent direct compile-time dependencies (Gradle `implementation project(...)`).
* **Dotted lines** represent network communication (HTTP/REST or RPC) at runtime.

<div align="center">
  <img src="docs/assets/global_architecture.svg" alt="Thrift Module Class Diagram" width="100%">
</div>

## Getting Started

### 1. Prerequisites
* **JDK 17** (Ensure `JAVA_HOME` is set)
* **Thrift Compiler** (e.g., `sudo apt install thrift-compiler`)

### 2. Configuration
Copy the environment template to create your local `.env` file:
```bash
cp .env.example .env
```

Add your TMDB API key inside the `.env` file.

> [!TIP]
> If you don't have one, you can [create a free account](https://www.themoviedb.org/signup) on TMDB and generate a key from your [account settings](https://www.themoviedb.org/settings/api).

## Running the Application

### 1. Start the Web Services
Use Gretty to start all web services simultaneously. Run this in your first terminal:
```bash
./gradlew farmRun
```

<details open>
<summary><b>Available Endpoints</b></summary>

* **Thrift Service:** `http://localhost:8080/thrift`
* **Virtual Service:** `http://localhost:8080/virtual`

</details>

### 2. Run the Interactive Client
Once the web services are up and running, open a **new terminal window** and start the CLI client:
```bash
./gradlew :client:run -q --console=plain
```
This will launch the interactive console application (`Main.java`), allowing you to type commands directly in the terminal to interact with the services.

> [!NOTE]
> The `-q --console=plain` flag mute Gradle's build logs and disable the dynamic progress bar to provide a clean interactive prompt.

## Authors

* [@Kybii17](https://github.com/Kybii17)
* [@KyroSaru](https://github.com/KyroSaru)
* [@Matt56410](https://github.com/Matt56410)

<br>

<div align="center">
  <p>This project is licensed under the <b>MIT License</b>.</p>
</div>
