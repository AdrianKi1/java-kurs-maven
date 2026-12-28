
package pl.kurs.adrian;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class Main {

    public static void main(String[] args) {

        ProductServiceImpl productService = new ProductServiceImpl();

        productService.addProduct(new Product(1, "Laptop", 3500.0));
        productService.addProduct(new Product(2, "Myszka", 120.0));

        for (Product product : productService.getAllProducts()) {
            System.out.println(product);
        }

        System.out.println("\nDane z pliku CSV:");

        readCsv();
    }

    public static void readCsv() {

        InputStream inputStream = Main.class
                .getClassLoader()
                .getResourceAsStream("data/sample-data.csv");

        if (inputStream == null) {
            System.out.println("Nie znaleziono pliku CSV!");
            return;
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Błąd odczytu pliku: " + e.getMessage());
        }
    }
}
