package repository;

import entity.User;
import service.Db;
import java.sql.*;

public class UserRepository {
    public User login(String name,String password){
        try{
            PreparedStatement ps=Db.getConnection().prepareStatement(
                    "SELECT * FROM users WHERE name=? AND password=?"
            );
            ps.setString(1,name);
            ps.setString(2,password);

            ResultSet rs=ps.executeQuery();
            if(rs.next())
                return new User(rs.getInt("id"), rs.getString("name"),rs.getString("role"));
        }catch(Exception e){e.printStackTrace();}
        return null;
    }
}