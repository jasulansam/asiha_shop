package service;

import entity.User;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ShopService shop = new ShopService();
    static Authorization auth = new Authorization();

    public static void main(String[] args) {

        System.out.println("=== LOGIN ===");
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        User user = auth.login(name, pass);

        if (user == null) {
            System.out.println("Wrong login or password");
            return;
        }

        System.out.println("Welcome, " + user.getRole());

        if (user.getRole().equals("ADMIN")) {
            adminMenu();
        } else {
            userMenu(user.getId());
        }
    }

    static void adminMenu() {
        while (true) {
            System.out.println("""
            \nADMIN MENU
            1. Add product
            2. Delete product
            3. View products
            4. Exit
            """);

            int c = sc.nextInt();

            if (c == 1) {
                System.out.print("Name: ");
                sc.nextLine();
                String n = sc.nextLine();
                System.out.print("Price: ");
                double p = sc.nextDouble();
                System.out.print("Quantity: ");
                int q = sc.nextInt();
                System.out.print("Category ID: ");
                int cat = sc.nextInt();
                shop.addProduct(n, p, q, cat);
            }

            if (c == 2) {
                System.out.print("Product ID: ");
                shop.deleteProduct(sc.nextInt());
            }

            if (c == 3) {
                shop.products().forEach(System.out::println);
            }

            if (c == 4) return;
        }
    }

    static void userMenu(int userId) {
        while (true) {
            System.out.println("""
            \nUSER MENU
            1. View categories
            2. Exit
            """);

            int c = sc.nextInt();

            if (c == 1) {
                shop.categories().forEach(System.out::println);
                System.out.print("Category ID: ");
                int cat = sc.nextInt();
                shop.productsByCategory(cat).forEach(System.out::println);
                System.out.print("Product ID: ");
                int id = sc.nextInt();
                System.out.print("Quantity: ");
                int q = sc.nextInt();
                shop.buy(id, q);
            }

            if (c == 2) return;
        }
    }
}