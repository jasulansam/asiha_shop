package service;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        ShopService shop=new ShopService();

        System.out.println("1.Admin  2.User");
        int role=sc.nextInt();

        if(role==1){
            while(true){
                System.out.println("\n1.Add product\n2.View all products\n3.Delete product\n4.Exit");
                int ch=sc.nextInt();

                if(ch==1){
                    System.out.print("Name: "); String n=sc.next();
                    System.out.print("Price: "); double p=sc.nextDouble();
                    System.out.print("Quantity: "); int q=sc.nextInt();
                    System.out.print("Category ID: "); int c=sc.nextInt();
                    shop.addProduct(n,p,q,c);
                }
                if(ch==2) shop.products().forEach(System.out::println);
                if(ch==3){ System.out.print("ID: "); shop.deleteProduct(sc.nextInt()); }
                if(ch==4) break;
            }
        }

        if(role==2){
            while(true){
                System.out.println("\n1.View categories\n2.Exit");
                int ch=sc.nextInt();

                if(ch==1){
                    shop.categories().forEach(System.out::println);
                    System.out.print("Choose category: ");
                    int c=sc.nextInt();
                    shop.productsByCategory(c).forEach(System.out::println);

                    System.out.print("Buy product id: ");
                    int id=sc.nextInt();
                    System.out.print("Quantity: ");
                    int q=sc.nextInt();
                    shop.buy(id,q);
                }
                if(ch==2) break;
            }
        }
    }
}
