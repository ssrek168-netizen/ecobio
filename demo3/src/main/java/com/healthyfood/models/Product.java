package com.healthyfood.models;

import java.util.ArrayList;
import java.util.List;

public class Product {
    private static int nextId = 1;
    private int id;
    private String name;
    private String description;
    private double price;
    private String category;
    private double rating;
    private List<Review> reviews;
    private int calories;
    private String ingredients;
    private String imagePath;

    public static class Review {
        private String username;
        private int rating;
        private String comment;

        public Review(String username, int rating, String comment) {
            this.username = username;
            this.rating = rating;
            this.comment = comment;
        }

        public String getUsername() { return username; }
        public int getRating() { return rating; }
        public String getComment() { return comment; }
    }

    public Product(String name, String description, double price,
                   String category, int calories, String ingredients, String imagePath) {
        this.id = nextId++;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.calories = calories;
        this.ingredients = ingredients;
        this.imagePath = imagePath;
        this.reviews = new ArrayList<>();
        this.rating = 0.0;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public List<Review> getReviews() { return reviews; }
    public double getRating() { return rating; }
    public int getCalories() { return calories; }
    public String getIngredients() { return ingredients; }
    public String getImagePath() { return imagePath; }

    public void addReview(String username, int rating, String comment) {
        reviews.add(new Review(username, rating, comment));
        updateRating();
    }

    private void updateRating() {
        if (reviews.isEmpty()) {
            rating = 0.0;
            return;
        }
        double sum = 0;
        for (Review review : reviews) {
            sum += review.getRating();
        }
        rating = sum / reviews.size();
    }
}