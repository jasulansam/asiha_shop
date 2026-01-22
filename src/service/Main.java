package service;

import controller.ProductController;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductController controller = new ProductController();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Show products");
            System.out.println("2. Buy product");
            System.out.println("0. Exit");

            int choice = sc.nextInt();

            if (choice == 1) {
                controller.showProducts();
            } else if (choice == 2) {
                System.out.print("Product ID: ");
                int id = sc.nextInt();
                System.out.print("Quantity: ");
                int qty = sc.nextInt();
                controller.buy(id, qty);
            } else {
                break;
            }
        }
    }
}

