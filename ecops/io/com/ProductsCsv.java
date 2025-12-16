package com.klu.ecops.io.com;

import com.klu.ecops.model.Item;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.LinkedHashMap;
import java.util.Map;

public class ProductsCsv {

    private static final String CSV_PATH =
            "src/com/klu/ecops/io/com/products.csv";

    public static Map<String, Item> loadProducts() {

        Map<String, Item> map = new LinkedHashMap<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(CSV_PATH))) {

            String line;
            boolean header = true;

            while ((line = br.readLine()) != null) {

                if (header) {
                    header = false;
                    continue;
                }

                String[] data = line.split(",");

                String id = data[0].trim();
                String name = data[1].trim();
                double price = Double.parseDouble(data[2].trim());
                int stock = Integer.parseInt(data[3].trim());

                Item item = new Item(id, name, price, stock);
                map.put(id, item);
            }

        } catch (Exception e) {
            System.out.println("CSV Error: " + e.getMessage());
        }

        return map;
    }
}
