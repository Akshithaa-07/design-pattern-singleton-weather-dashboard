// Task 2: Simple Design Pattern Implementation
// Design Pattern: Singleton
// Application: Weather Dashboard

// Singleton class
class WeatherService {

    // Stores the single instance of WeatherService
    private static WeatherService instance;

    // Weather information
    private String city;
    private double temperature;
    private String condition;

    // Private constructor
    // Prevents other classes from creating WeatherService objects directly
    private WeatherService() {
        System.out.println("WeatherService object created.");
    }

    // Returns the single instance of WeatherService
    public static WeatherService getInstance() {

        // Create the object only if it does not already exist
        if (instance == null) {
            instance = new WeatherService();
        }

        return instance;
    }

    // Method to update weather information
    public void updateWeather(String city, double temperature, String condition) {
        this.city = city;
        this.temperature = temperature;
        this.condition = condition;
    }

    // Method to display weather information
    public void displayWeather() {
        System.out.println();
        System.out.println("----- Weather Dashboard -----");
        System.out.println("City        : " + city);
        System.out.println("Temperature : " + temperature + " °C");
        System.out.println("Condition   : " + condition);
    }
}


// Main class
public class WeatherDashboard {

    public static void main(String[] args) {

        System.out.println("=== Weather Dashboard ===");

        // Get the first Singleton instance
        WeatherService weather1 = WeatherService.getInstance();

        // Update weather information
        weather1.updateWeather(
                "Coimbatore",
                28.5,
                "Partly Cloudy"
        );

        // Display weather information
        weather1.displayWeather();


        // Get the Singleton instance again
        WeatherService weather2 = WeatherService.getInstance();

        System.out.println();
        System.out.println("Checking Singleton Pattern...");

        // Check whether both references point to the same object
        if (weather1 == weather2) {

            System.out.println(
                    "weather1 and weather2 refer to the SAME object."
            );

            System.out.println(
                    "Singleton Pattern is working successfully!"
            );

        } else {

            System.out.println(
                    "Different objects were created."
            );
        }


        // Update weather using the second reference
        weather2.updateWeather(
                "Chennai",
                32.0,
                "Sunny"
        );


        // Display weather using the first reference
        System.out.println();
        System.out.println("Weather displayed using weather1:");

        weather1.displayWeather();


        // Explanation
        System.out.println();
        System.out.println(
                "Notice that the data changed because"
        );

        System.out.println(
                "weather1 and weather2 are the SAME object."
        );
    }
}