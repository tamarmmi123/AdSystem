# Project Title

## Description
This project is a Spring Boot application that manages advertisements. It provides a RESTful API to retrieve active advertisements based on specified areas. The application supports image uploads and serves them statically.

## Features
- RESTful API for managing advertisements
- Fetch active advertisements by area
- Static serving of images
- Unit tests for controller functionality

## Project Structure
```
demo
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── demo
│   │   │               ├── Application.java
│   │   │               ├── controllers
│   │   │               │   └── AdvertisementController.java
│   │   │               ├── services
│   │   │               │   └── AdvertisementService.java
│   │   │               ├── repositories
│   │   │               │   └── AdvertisementRepository.java
│   │   │               └── entities
│   │   │                   └── Advertisement.java
│   │   └── resources
│   │       ├── application.properties
│   │       └── static
│   │           └── images
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── demo
│                       └── AdvertisementControllerTest.java
├── images
├── pom.xml
└── README.md
```

## Setup Instructions
1. Clone the repository.
2. Navigate to the project directory.
3. Ensure you have Maven installed.
4. Run `mvn clean install` to build the project.
5. Start the application with `mvn spring-boot:run`.

## Usage
- Access the API at `http://localhost:8080/api/ads`.
- Use the endpoint `/api/ads/active?area={area}` to fetch active advertisements for a specific area.

## Contributing
Contributions are welcome! Please open an issue or submit a pull request for any enhancements or bug fixes.

## License
This project is licensed under the MIT License.