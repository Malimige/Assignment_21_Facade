package facade.api;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        ApiFacade apiFacade = new ApiFacade();

        try {
            System.out.println("=== Chuck Norris Joke ===");
            String joke = apiFacade.getAttributeValueFromJson(
                    "https://api.chucknorris.io/jokes/random",
                    "value"
            );
            System.out.println(joke);

            System.out.println("\n=== Exchange Rate API ===");
            String baseCurrency = apiFacade.getAttributeValueFromJson(
                    "https://api.fxratesapi.com/latest",
                    "base"
            );
            System.out.println("Base currency: " + baseCurrency);

            System.out.println("\n=== Error Handling Test ===");
            String missingAttribute = apiFacade.getAttributeValueFromJson(
                    "https://api.chucknorris.io/jokes/random",
                    "wrongAttribute"
            );
            System.out.println(missingAttribute);

        } catch (IllegalArgumentException e) {
            System.out.println("Attribute error: " + e.getMessage());

        } catch (IOException e) {
            System.out.println("API request error: " + e.getMessage());
        }
    }
}