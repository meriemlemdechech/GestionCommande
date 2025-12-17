package com.example.gestioncommande;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> products;

    public Order() {
        products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public double totalPrice() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    public void showOrder() {
        System.out.println("----- Commande -----");
        for (Product p : products) {
            System.out.println(p);
        }
        System.out.println("Total : " + totalPrice() + " €");
    }

    public static void main(String[] args) {
        Order order = new Order();
        order.addProduct(new Product("Clavier", 25));
        order.addProduct(new Product("Souris", 15));
        order.showOrder();
    }
}

