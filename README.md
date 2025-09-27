# The Drone – Smart Drone Delivery System

**The Drone** is an innovative technology platform developed to support drone-based urgent package delivery in hard-to-reach or remote locations. The application is built using **Spring Boot** and manages a fleet of 10 drones, enabling efficient, small-payload logistics through automated drone delivery.

## Start: Pre-requisites
Before you can run **The Drone** Spring Boot application, ensure the following are installed on your system:

## Java Development Kit (JDK)

- **Version:** Java 17 or higher
- **Required:** Yes (to run the JAR)
- **Check if installed via command prompt:**
  java -version

## Postman
- To run the endoints
## End: Pre-requisites

## Features
- Registring a drone (single/batch)
- Loading a drone with medications by drone's serial or id
- Batch delivery of the medications for all loaded drones
- Check the loaded medications for a specific drone by drone's serial or id
- Check the drone availability for loading
- Check all drones by state - {IDLE, LOADING, LOADED, DELIVERING, DELIVERED, RETURNING}
- Check the battery percentage of all the drones
- Scheduler to handle drone state transition

## Tech Stack
- Java 21
- Spring Boot 3.x
- Spring Web (REST APIs)
- Spring Data JPA
- H2 (in-memory) / MySQL (optional)
- Maven
- Lombok
- Mapstruct
- IDE (e.g., IntelliJ IDEA, VS Code)

## BUILD
# Clean and build the project thru IDE
mvn clean install OR ./mvnw clean install

## RUN
# Run the project thru IDE
mvn spring-boot:run OR ./mvnw spring-boot:run

# Run the project thru command line
java -jar <project_path>/target/drone-service-0.0.1-SNAPSHOT.jar

## TEST
# Local Address: http://localhost:8080

# To access the in memory database(H2): http://localhost:8080/h2-console

# For reference
DroneState = {IDLE,LOADING,LOADED,DELIVERING,DELIVERED,RETURNING}
DroneModel and WeightLimit = {Lightweight - 400g, Middleweight - 600g, Cruiserweight - 800g, Heavyweight - 1000g}

# Step 1: @POST /api/drones - Register a batch drones
curl --location 'http://localhost:8080/api/drones/register' \
--header 'Content-Type: application/json' \
--data '[
    {
        "serialNumber": "D1",
        "model": "Lightweight"
    },
    {
        "serialNumber": "D2",
        "model": "Middleweight"
    },
    {
        "serialNumber": "D3",
        "model": "Cruiserweight"
    },
    {
        "serialNumber": "D4",
        "model": "Heavyweight"
    }
]'

# Step 2: @GET /api/drones?state=IDLE - Check the registered drones
curl --location 'http://localhost:8080/api/drones?state=IDLE'

# Step 3: @POST /api/drones/{serialOrId}/load - Load medications to the specific drone (Get the serial or id in step 2's response)
curl --location 'http://localhost:8080/api/drones/{serialOrId}/load' \
--header 'Content-Type: application/json' \
--data '[
    {
        "name": "Paracetamol-001",
        "weight": "100",
        "code": "PAR_001"
    },
    {
        "name": "Paracetamol-001",
        "weight": "100",
        "code": "PAR_002"
    },
    {
        "name": "Paracetamol-003",
        "weight": "100",
        "code": "PAR_003"
    },
    {
        "name": "Paracetamol-004",
        "weight": "100",
        "code": "PAR_004"
    }
]'

# Step 4: @GET /api/drones/{serialOrId}/medications - Check the loaded medications in the specific drone
curl --location 'http://localhost:8080/api/drones/{serialOrId}/medications'

# Step 5: @GET /api/drones?state=LOADED - Check the loaded drones for verification
curl --location 'http://localhost:8080/api/drones?state=LOADED'

# Step 6: @POST /api/drones/deliver - Deliver the medications for all loaded drones
curl --location --request POST 'http://localhost:8080/api/drones/deliver'

# Step 7: @GET /api/drones/battery-percentage - Check the battery parcentage of all the drones
curl --location 'http://localhost:8080/api/drones/battery-percentage'

# Step 8: @GET /api/drones/{serialOrId}/available - Check the availability of the specific drone for loading
curl --location 'http://localhost:8080/api/drones/{serialOrId}/available'