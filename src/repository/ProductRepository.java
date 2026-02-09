package repository;

import entity.Product;
import service.Db;
import java.sql.*;
import java.util.*;

public class ProductRepository {

    public void addProduct(String name,double price,int quantity,int catId) {
        if(price<=0 || quantity<=0){ System.out.println("Invalid data"); return; }

        try {
            PreparedStatement ps = Db.getConnection().prepareStatement(
                    "INSERT INTO products(name,price,quantity,category_id) VALUES (?,?,?,?)");
            ps.setString(1,name);
            ps.setDouble(2,price);
            ps.setInt(3,quantity);
            ps.setInt(4,catId);
            ps.executeUpdate();
        } catch(Exception e){ e.printStackTrace(); }
    }

    public void deleteProduct(int id){
        try {
            PreparedStatement ps = Db.getConnection()
                    .prepareStatement("DELETE FROM products WHERE id=?");
            ps.setInt(1,id);
            ps.executeUpdate();
        } catch(Exception e){ e.printStackTrace(); }
    }

    public List<Product> findAllWithCategory(){
        List<Product> list=new ArrayList<>();
        try{
            ResultSet rs=Db.getConnection().createStatement().executeQuery(
                    "SELECT p.id,p.name,p.price,p.quantity,c.name AS category " +
                            "FROM products p JOIN categories c ON p.category_id=c.id");

            while(rs.next())
                list.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getString("category")));
        }catch(Exception e){e.printStackTrace();}
        return list;
    }

    public List<Product> findByCategory(int catId){
        List<Product> list=new ArrayList<>();
        try{
            PreparedStatement ps=Db.getConnection().prepareStatement(
                    "SELECT p.id,p.name,p.price,p.quantity,c.name AS category " +
                            "FROM products p JOIN categories c ON p.category_id=c.id WHERE c.id=?");
            ps.setInt(1,catId);
            ResultSet rs=ps.executeQuery();

            while(rs.next())
                list.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getString("category")));
        }catch(Exception e){e.printStackTrace();}
        return list;
    }

    public void buyProduct(int id,int quantity){
        try{
            PreparedStatement ps=Db.getConnection().prepareStatement(
                    "UPDATE products SET quantity = quantity - ? WHERE id=? AND quantity >= ?");
            ps.setInt(1,quantity);
            ps.setInt(2,id);
            ps.setInt(3,quantity);
            int rows=ps.executeUpdate();
            System.out.println(rows>0?"Purchase successful":"Not enough stock");
        }catch(Exception e){e.printStackTrace();}
    }
}