package app;

public class Main {

    private static final double CELSIUS_MULTIPLIER = 5.0 / 9.0;

    public static void main(String[] args) {
        System.out.println("App for converting Celsius to Fahrenheit and vice versa.");

        double fahrenheitValue = 75.0;
        double celsiusResult = convertFahrenheitToCelsius(fahrenheitValue);
        System.out.printf("Result of conversion of %.2f fahrenheit is %.2f celsius.%n",
                fahrenheitValue, celsiusResult);
    }

    private static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * CELSIUS_MULTIPLIER;
    }
}
