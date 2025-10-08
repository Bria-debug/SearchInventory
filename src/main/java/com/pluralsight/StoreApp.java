package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class StoreApp {
    public static void main(String[] args) {
        System.out.println("---Welcome to Super Duper's Product Inventory System---\n");
        run();
    }
        public static void r
        try {
            BufferedReader bufReader = new BufferedReader(new FileReader("src/main/resources/inventory.csv"));
            String input;

            while((input = bufReader.readLine()) != null) {
                String[] tokens = input.split("\\|");

                int id = Integer.parseInt(tokens[0]); //id
                String name = tokens[1];
                float price = Float.parseFloat(tokens[2]);

                    inventory.add(new Product(id, name, price));

                }

            }

            System.out.println(inventoryList[0].getList());

            bufReader.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}


            ArrayList<Product> inventory = getInventory();
            Scanner scanner = new Scanner(System.in);

            System.out.println("We carry the following inventory: ");

            for (int i = 0; i < inventory.size(); i++) {
                Product p = inventory.get(i);
                System.out.printf("ID: %d %s - Price: $%.2f", p.getId(), p.getName(), p.getPrice());
            }
        }
        public static ArrayList<Product> getInventory() {
            ArrayList<Product> inventory = new ArrayList<Product>();
            // this method loads product objects into inventory
            // and its details are not shown

            inventory.add(new Product(1234,"Tibetan Singing Bowl",80.00f));
            inventory.add(new Product(12345,"Kalimba",15.00f));
            inventory.add(new Product(5555,"Obsidian Mirror",111.00f));
            inventory.add(new Product(4444,"Quartz Pendulum",30.00f));
            inventory.add(new Product(4444,"Metatrons Cube", 369.00f));
            return inventory;

        }
    }

