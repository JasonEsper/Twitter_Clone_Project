package twitter;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class Following {
    public static void followUser(Follows follow){
        try{
            Connection connection = DatabaseConnection.getConnection();
            
            String query = "insert into following ( followed_by_user_id, following_user_id ) "
                    + " values ( ?, ? )";
            
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, follow.getFollowed_by_user_id());
            statement.setInt(2, follow.getFollowing_user_id());
            statement.execute();
            statement.close();
            connection.close();
        } catch ( Exception ex ){
            System.out.println(ex);
        }
    }

    public static void unfollow(Follows follow){
        try{
            Connection connection = DatabaseConnection.getConnection();
            
            String query = "delete from following where id = ? ";
            
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, follow.getId());
            statement.execute();
            statement.close();
            connection.close();
        } catch ( Exception ex ){
            System.out.println(ex);
        }
    }
       
    public static ArrayList<Follows> getFollows(int user_id){
        ArrayList<Follows> follows = new ArrayList<>();
        try{
            Connection connection = DatabaseConnection.getConnection();      
            
            String query = "select id, following_user_id from following where followed_by_user_id = ?";
            
            PreparedStatement statement = connection.prepareStatement(query);            
            statement.setInt(1, user_id);
            ResultSet results = statement.executeQuery();
                  
            while ( results.next() ){
                int id = results.getInt("id");
                int followingUserId = results.getInt("following_user_id");
                Follows follow = new Follows(id,user_id,followingUserId);
                follows.add(follow);
            }
            
            results.close();
            statement.close();
            connection.close();
        } catch ( Exception ex ){
            System.out.println(ex);
        }
        
        return follows;
    }   
}
