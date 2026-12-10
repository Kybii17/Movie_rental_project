# Module: Model

---

## Overview
The `model` module defines the core of the project. It defines movie records and visualization details, handles duplicate detection and updates, and pre-generate the initial dataset from the JSON resource (`movies_100.json`).

## Architecture & Class Diagram

<div>
  <img src="assets/model_diagram.svg" alt="Model Module Class Diagram" width="100%">
</div>

## Key Components

- `Movie` & `VisualisationInfo`: The core model classes representing a movie and its associated viewing record.
- `MovieModel`: The service interface defining the core operations.
- `MovieModelImpl`: An implementation backed by an `ArrayList`.
- `MovieModelFactory`: A singleton factory that initializes `MovieModelImpl` with a static initializer block by parsing `/movies_100.json` with Jackson.
- `MovieAlreadyExists` & `MovieNotFoundException`: Custom exceptions thrown when attempting to add a duplicate un-watched movie or querying an unknown title.

## Package Structure

```text
model/
├── src/main/
│   ├── java/fr/univangers/kml/
│   │   ├── MovieModelFactory.java              # Singleton factory & JSON dataset loader
│   │   ├── MovieModelImpl.java                 # In-memory implementation of MovieModel
│   │   ├── models/
│   │   │   ├── Movie.java                      # Movie entity
│   │   │   ├── MovieModel.java                 # Logic interface
│   │   │   └── VisualisationInfo.java          # Viewing date & score entity
│   │   └── exceptions/
│   │       ├── MovieAlreadyExists.java         # Duplicate movie exception
│   │       └── MovieNotFoundException.java     # Missing movie exception
│   └── resources/
│       └── movies_100.json                     # Initial dataset
└── build.gradle