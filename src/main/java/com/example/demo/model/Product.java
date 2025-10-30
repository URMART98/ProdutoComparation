
package com.example.demo.model;

import java.util.Map;
public class Product {
    public Product() {
    }

    public Product(int id, String name, double price, String description, String image, Map<String, String> specs) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.image = image;
        this.specs = specs;
    }

    private int id;
    private String name;
    private double price;
    private String description;
    private String image;
    private Map<String, String> specs;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public Map<String, String> getSpecs() { return specs; }
    public void setSpecs(Map<String, String> specs) { this.specs = specs; }
}
