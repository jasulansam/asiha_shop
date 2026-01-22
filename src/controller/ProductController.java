package controller;

import service.ShopService;
import repository.ProductRepository;
import entity.Product;


public class ProductController {
    private ProductRepository repo = new ProductRepository();
    private ShopService service = new ShopService();

    public void showProducts() {
        repo.findAll().forEach(p ->
                System.out.println(p.getId() + " | " + p.getName() + " | " + p.getPrice() + " | " + p.getQuantity())
        );
    }

    public void buy(int id, int qty) {
        service.buyProduct(id, qty);
    }
}
