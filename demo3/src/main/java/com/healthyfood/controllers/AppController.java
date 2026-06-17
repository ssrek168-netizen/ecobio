package com.healthyfood.controllers;

import com.healthyfood.models.*;
import java.util.*;

public class AppController {
    private List<User> users;
    private User currentUser;
    private List<Product> products;
    private Cart cart;
    private List<Integer> favorites;

    public AppController() {
        this.users = new ArrayList<>();
        this.products = new ArrayList<>();
        this.cart = new Cart();
        this.favorites = new ArrayList<>();
        this.currentUser = null;

        users.add(new User("admin", "admin123", "admin@test.com"));
        initProducts();
    }

    private void initProducts() {
        products.add(new Product(
                "Гречка органическая",
                "Высококачественная гречка из экологически чистых районов",
                149.99, "Крупы", 343, "Гречневая крупа",
                "https://cdn.food.ru/unsigned/fit/640/480/ce/0/czM6Ly9tZWRpYS9waWN0dXJlcy8yMDIzMTExMi85YjZIS28uanBlZw.jpg"
        ));

        products.add(new Product(
                "Овсянка с ягодами",
                "Быстрая овсянка с сушеными ягодами и медом",
                89.99, "Каши", 389, "Овсяные хлопья, сушеная клюква, черника",
                "https://cdn.food.ru/unsigned/fit/640/480/ce/0/czM6Ly9tZWRpYS9waWN0dXJlcy8yMDIzMDQxMi8zZ1hHTE4uanBlZw.jpg"
        ));

        products.add(new Product(
                "Протеиновый батончик",
                "Энергетический батончик с высоким содержанием белка",
                129.99, "Снэки", 420, "Протеиновая смесь, орехи, мед",
                "https://media.komus.ru/medias/sys_master/product-images/product-images/hb6/h96/13678290894878/2290840-1-800Wx800H.jpg"
        ));

        products.add(new Product(
                "Зеленый смузи",
                "Натуральный смузи из шпината, яблока и банана",
                199.99, "Напитки", 150, "Шпинат, яблоко, банан, сельдерей",
                "https://cdn.food.ru/unsigned/fit/640/480/ce/0/czM6Ly9tZWRpYS9waWN0dXJlcy8yMDI0MDcxMC8zUDRMS1IucG5n.jpg"
        ));

        products.add(new Product(
                "Чиа пудинг",
                "Полезный десерт из семян чиа с кокосовым молоком",
                159.99, "Десерты", 280, "Семена чиа, кокосовое молоко, мед",
                "https://cdnn21.img.ria.ru/images/07e9/02/0d/1999121535_401:0:1217:816_1920x0_80_0_0_2b7ada6e3fb542eea16ecabc29958fc8.jpg"
        ));

        products.add(new Product(
                "Ореховая смесь",
                "Смесь из миндаля, грецких орехов и кешью",
                249.99, "Орехи", 580, "Миндаль, грецкий орех, кешью",
                "https://main-cdn.sbermegamarket.ru/big2/hlr-system/-19/554/661/571/272/0/600015321976b1.jpeg" +
                        "" +
                        "" +
                        ""
        ));
    }

    public boolean register(String username, String password, String email) {
        if (username.isEmpty() || password.isEmpty() || email.isEmpty()) {
            return false;
        }
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return false;
            }
        }
        users.add(new User(username, password, email));
        return true;
    }

    public boolean login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                currentUser = user;
                favorites.clear();
                return true;
            }
        }
        return false;
    }

    public void logout() {
        currentUser = null;
        cart.clear();
        favorites.clear();
    }

    public User getCurrentUser() { return currentUser; }
    public boolean isLoggedIn() { return currentUser != null; }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public Product getProductById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    public boolean addReview(int productId, String username, int rating, String comment) {
        if (rating < 1 || rating > 5 || comment.isEmpty()) {
            return false;
        }
        Product product = getProductById(productId);
        if (product == null) {
            return false;
        }
        product.addReview(username, rating, comment);
        return true;
    }

    public void addToCart(int productId) {
        Product product = getProductById(productId);
        if (product != null) {
            cart.addItem(product, 1);
        }
    }

    public void addToCart(Product product, int quantity) {
        cart.addItem(product, quantity);
    }

    public void removeFromCart(int productId) {
        cart.removeItem(productId);
    }

    public void updateCartQuantity(int productId, int quantity) {
        cart.updateQuantity(productId, quantity);
    }

    public Cart getCart() { return cart; }
    public double getCartTotal() { return cart.getTotalPrice(); }
    public void clearCart() { cart.clear(); }
    public boolean isCartEmpty() { return cart.isEmpty(); }

    public boolean toggleFavorite(int productId) {
        if (favorites.contains(productId)) {
            favorites.remove(Integer.valueOf(productId));
            return false;
        } else {
            favorites.add(productId);
            return true;
        }
    }

    public boolean isFavorite(int productId) {
        return favorites.contains(productId);
    }

    public List<Integer> getFavorites() {
        return new ArrayList<>(favorites);
    }

    public double getCardBalance() {
        return currentUser != null ? currentUser.getCardBalance() : 0.0;
    }

    public void topUpCard(double amount) {
        if (currentUser != null && amount > 0) {
            currentUser.addBalance(amount);
        }
    }

    public boolean payFromCard(double amount) {
        if (currentUser != null && currentUser.subtractBalance(amount)) {
            return true;
        }
        return false;
    }
}