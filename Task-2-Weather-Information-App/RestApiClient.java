
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RestApiClient {

    // HTTP client used to communicate with online APIs
    static HttpClient client = HttpClient.newHttpClient();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== WEATHER INFORMATION APP =====");
        System.out.print("Enter city name: ");
        String city = scanner.nextLine().trim();

        try {
            // Step 1: Get city coordinates
            String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);

            String geoUrl = "https://geocoding-api.open-meteo.com/v1/search?name="
                    + encodedCity + "&count=1&language=en&format=json";

            String geoResponse = sendRequest(geoUrl);

            // Check if the city search returned no results
if (geoResponse.matches("(?s).*\"results\"\\s*:\\s*(null|\\[\\s*\\]).*")) {
    System.out.println("City not found. Please check the city name.");
    return;
}

// Extract latitude and longitude from JSON
String latitude = extractValue(geoResponse, "latitude");
String longitude = extractValue(geoResponse, "longitude");

if (latitude == null || longitude == null) {
    System.out.println("City not found. Please check the city name.");
    return;
}

            // Step 2: Fetch weather data using coordinates
            String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude="
                    + latitude + "&longitude=" + longitude
                    + "&current=temperature_2m,relative_humidity_2m,wind_speed_10m,weather_code";

            String weatherResponse = sendRequest(weatherUrl);

            // Extract weather information from JSON
            String temperature = extractValue(weatherResponse, "temperature_2m");
            String humidity = extractValue(weatherResponse, "relative_humidity_2m");
            String windSpeed = extractValue(weatherResponse, "wind_speed_10m");
            String weatherCode = extractValue(weatherResponse, "weather_code");

            // Step 3: Display the results
            System.out.println("\n===== WEATHER REPORT =====");
            System.out.println("City        : " + city);
            System.out.println("Temperature : " + temperature + " °C");
            System.out.println("Humidity    : " + humidity + " %");
            System.out.println("Wind Speed  : " + windSpeed + " km/h");
            System.out.println("Condition   : " + getWeatherCondition(weatherCode));

        } catch (Exception e) {
            System.out.println("Error fetching weather data.");
            System.out.println("Details: " + e.getMessage());
        }

        scanner.close();
    }

    // Sends an HTTP GET request and returns the response body
    static String sendRequest(String url) throws Exception {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("HTTP error: " + response.statusCode());
        }

        return response.body();
    }

    // Extracts a simple value from a JSON response using a regular expression
    static String extractValue(String json, String key) {

        Pattern pattern = Pattern.compile(
                "\"" + Pattern.quote(key) + "\"\\s*:\\s*(-?\\d+(?:\\.\\d+)?)");

        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return matcher.group(1);
        }

        return null;
    }

    // Converts weather codes into readable descriptions
    static String getWeatherCondition(String code) {

        if (code == null) {
            return "Unknown";
        }

        switch (code) {
            case "0":
                return "Clear sky";
            case "1":
            case "2":
            case "3":
                return "Mainly clear / cloudy";
            case "45":
            case "48":
                return "Fog";
            case "51":
            case "53":
            case "55":
                return "Drizzle";
            case "61":
            case "63":
            case "65":
                return "Rain";
            case "71":
            case "73":
            case "75":
                return "Snow";
            case "80":
            case "81":
            case "82":
                return "Rain showers";
            case "95":
            case "96":
            case "99":
                return "Thunderstorm";
            default:
                return "Weather code " + code;
        }
    }
}