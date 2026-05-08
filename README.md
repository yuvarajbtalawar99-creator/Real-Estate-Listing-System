# Real Estate Listing System

## Project Overview

Real Estate Listing System is a full-stack mini project built with Java 17, Spring Boot 3, Spring Web, Spring Data JPA, H2 Database, HTML, CSS, and JavaScript Fetch API. It allows users to view property listings and filter them by BHK type, location, and price range.

The application demonstrates MVC/layered architecture, REST APIs, JPA entity mapping, database integration, exception handling, and frontend-backend integration.

## Backend Code Structure

```text
src/main/java/com/realestate/listing
├── controller/PropertyController.java
├── exception/BadRequestException.java
├── exception/GlobalExceptionHandler.java
├── model/Property.java
├── repository/PropertyRepository.java
├── service/PropertyService.java
├── service/PropertyServiceImpl.java
└── RealEstateApplication.java
```

## Frontend Code Structure

```text
src/main/resources/static
├── index.html
├── style.css
└── script.js
```

## Database Setup

The project uses H2 in-memory database by default.

- H2 console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:realestatedb`
- Username: `sa`
- Password: leave empty

Sample property data is inserted automatically when the application starts.

Optional MySQL settings are included as comments in `src/main/resources/application.properties`.

## How to Run

### Run from IntelliJ IDEA

1. Open the `RealEstateApp` folder in IntelliJ IDEA.
2. Wait for Maven to import dependencies.
3. Make sure Project SDK is Java 17 or above.
4. Open `src/main/java/com/realestate/listing/RealEstateApplication.java`.
5. Click the green Run button beside the `main` method.
6. Open `http://localhost:8080` in a browser.

### Run from Terminal

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

## API Endpoints

### Add Property

`POST /api/properties`

Request body:

```json
{
  "title": "Metro Garden Homes",
  "bhk": "2 BHK",
  "location": "Delhi",
  "price": 8500000,
  "areaSqFt": 1250,
  "description": "Apartment near metro station with parking.",
  "imageUrl": "https://example.com/property.jpg"
}
```

### Fetch All Properties

`GET /api/properties`

### Filter Properties

`GET /api/properties?bhk=2%20BHK&location=Bengaluru&minPrice=5000000&maxPrice=10000000`

### Pagination and Sorting

`GET /api/properties?page=0&size=6&sortBy=price&direction=asc`

Allowed sort fields: `id`, `title`, `bhk`, `location`, `price`, `areaSqFt`

## Viva Explanation

This project follows layered architecture. The `PropertyController` receives HTTP requests and exposes REST endpoints. The `PropertyService` contains business logic such as validation, filtering, pagination, and sorting. The `PropertyRepository` extends `JpaRepository`, so Spring Data JPA handles database operations. The `Property` class is a JPA entity mapped to the `properties` table.

The frontend is built using HTML, CSS, and JavaScript. JavaScript uses the Fetch API to call Spring Boot REST endpoints. Results are rendered dynamically as cards without refreshing the page. H2 database stores sample property data during runtime, and the H2 console can be used to inspect records.

## Future Enhancements

- User login and admin role management
- Image upload instead of image URL
- Favorite or shortlist properties
- Advanced search by area, amenities, and property type
- MySQL deployment profile
- Cloud deployment with a hosted database
