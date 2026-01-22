package service;

import repository.ProductRepository;
import entity.Product;
import java.util.*;

public class ShopService {
    private final ProductRepository repo = new ProductRepository();

    public void buyProduct(int productId, int quantity) {
        List<Product> products = repo.findAll();

        for (Product p : products) {
            if (p.getId() == productId) {
                if (p.getQuantity() >= quantity) {
                    repo.decreaseQuantity(productId, quantity);
                    System.out.println("Purchase successful!");
                } else {
                    System.out.println("Not enough products in stock.");
                }
                return;
            }
        }
        System.out.println("Product not found.");
    }
}
