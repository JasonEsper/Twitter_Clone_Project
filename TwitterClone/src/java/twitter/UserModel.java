package twitter;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class UserModel {
    public static ArrayList<User> getUsers(){
        ArrayList<User> users = new ArrayList<>();
        try {
            Connection connection = DatabaseConnection.getConnection();
            Statement statement = connection.createStatement();
            ResultSet results = statement.executeQuery("select * from user");
            while (results.next()){
                int id = results.getInt("id");
                String username = results.getString("username");
                String password = results.getString("password");
                User user = new User(id, username, password);
                users.add(user);
            }
            results.close();
            statement.close();
            connection.close();
        } catch (Exception ex){
            System.out.println(ex);
        }
        return users;
    }
    
    public static void addUser(User user){
        
    }
}