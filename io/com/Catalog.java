package com.klu.io.com;

import com.klu.ecops.model.Item;
import java.util.*;
import java.io.*;

public class Catalog {

    public static Map<String, Item> getDefault() {

        Map<String, Item> map = new LinkedHashMap<>();

        try (
            BufferedReader br =
                    new BufferedReader(new FileReader("items.csv"))
        ) {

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

                map.put(id, new Item(id, name, price, stock));
            }

            System.out.println("✅ Products loaded from CSV file.");

        } catch (Exception e) {

            System.out.println("⚠ CSV not found. Using default products.");

            map.put("I101", new Item("I101", "Notebook", 60, 50));
            map.put("I102", new Item("I102", "Pen", 10, 100));
            map.put("I103", new Item("I103", "Backpack", 799, 20));
        }

        return map;
    }
}
