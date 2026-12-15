# Weather Information App (REST API)

A console application that asks for a city, retrieves its coordinates using the Open-Meteo Geocoding API, and requests current weather information from the Open-Meteo Forecast API.

## Information Displayed
- Temperature
- Relative humidity
- Wind speed
- A readable description derived from the weather code

## Concepts Used
- Java `HttpClient`, `HttpRequest`, and `HttpResponse`
- HTTP GET requests and REST APIs
- URL encoding
- Processing JSON response text
- Exception handling

## Requirements
- JDK 11 or later
- Internet connection

## Run
```bash
javac RestApiClient.java
java RestApiClient
```

When prompted, enter a city name. The application requires access to the Open-Meteo API endpoints.
