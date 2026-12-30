package com.onehundreddays.phaseOne;

public class DayEight {
    //  Modern 'switch' expressions returning values with arrow ('->') cases
    String describeWeather(Integer tempFahrenheit) {
        return switch (tempFahrenheit) {
            case null -> "Temperature unavailable";
            case Integer i when i < 32 -> "Freezing (" + i + "°F)";
            case Integer i when i >= 32 && i <= 59 -> "Chilly (" + i + "°F)";
            case Integer i when i >= 60 && i <= 79 -> "Pleasant (" + i + "°F)";
            case Integer i when i >= 80 && i <= 95 -> "Warm (" + i + "°F)";
            case Integer i -> "Extreme heat warning! Call a doctor! (" + i + "°F)";
        };
    }
    public static void main(String[] args) {
        //  Example usage of the describeWeather method
        DayEight dayEight  = new DayEight();
        System.out.println("Today's weather: " + dayEight.describeWeather(76));  // Output: Pleasant
        System.out.println("Today's weather: " + dayEight.describeWeather(4));  // Output: Freezing
        System.out.println("Today's weather: " + dayEight.describeWeather(90));  // Output: Warm
        System.out.println("Today's weather: " + dayEight.describeWeather(45));  // Output: Chilly
        System.out.println("Today's weather: " + dayEight.describeWeather(115));  // Output: Extreme heat warning! Call a doctor! (115°F)
        System.out.println("Today's weather: " + dayEight.describeWeather(null));  // Output: Temperature unavailable
    }
}
