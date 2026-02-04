package repository;

import entity.Category;
import service.Db;
import java.sql.*;
import java.util.*;

public class CategoryRepository {
    public List<Category> findAll() {
        List<Category> list = new ArrayList<>();
        try {
            ResultSet rs = Db.getConnection().createStatement().executeQuery("SELECT * FROM categories");
            while (rs.next())
                list.add(new Category(rs.getInt("id"), rs.getString("name")));
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}