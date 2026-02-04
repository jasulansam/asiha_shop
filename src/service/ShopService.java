package service;

import repository.*;
import java.util.*;

public class ShopService {
    private ProductRepository productRepo=new ProductRepository();
    private CategoryRepository categoryRepo=new CategoryRepository();

    public void addProduct(String n,double p,int q,int c){ productRepo.addProduct(n,p,q,c); }
    public void deleteProduct(int id){ productRepo.deleteProduct(id); }
    public List products(){ return productRepo.findAllWithCategory(); }
    public List categories(){ return categoryRepo.findAll(); }
    public List productsByCategory(int c){ return productRepo.findByCategory(c); }
    public void buy(int id,int q){ productRepo.buyProduct(id,q); }
}