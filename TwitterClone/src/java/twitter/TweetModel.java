package twitter;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.sql.Timestamp;

public class TweetModel {
    public static void addTweet(Tweet tweet){
        try{
            Connection connection = DatabaseConnection.getConnection();
            
            String query = "insert into tweet ( user_id, text ) "
                    + " values ( ?, ? )";
            
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, tweet.getUser_id());
            statement.setString(2, tweet.getText());
            statement.execute();
            statement.close();
            connection.close();
            
        } catch (Exception ex){
            System.out.println(ex);
        }
    }
    
    public static ArrayList<Tweet> getTweets(){ 
        ArrayList<Tweet> tweets = new ArrayList<>();
        
        try{
            Connection connection = DatabaseConnection.getConnection();
            Statement statement = connection.createStatement();
            ResultSet results = statement.executeQuery("select * from tweet");
            
            while ( results.next() ){
                int id = results.getInt("id");
                String text = results.getString("text");
                Timestamp timestamp = results.getTimestamp("timestamp");
                Integer user_id = results.getInt("user_id");
                int likes = results.getInt("likes");
                
                Tweet tweet = new Tweet(id, text, timestamp, user_id, likes);
                                
                tweets.add(tweet);
            }
            
            results.close();
            statement.close();
            connection.close();
        }
        catch ( Exception ex ){
            System.out.println(ex);
        }
        
        return tweets;
    }
    
    public static ArrayList<Tweet> getUserTweets(int id_request){
                
        ArrayList<Tweet> tweets = new ArrayList<>();
        
        try{
            Connection connection = DatabaseConnection.getConnection();
           
             String query = "select * from tweet "
                    + " where user_id = ? ";
            
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id_request);
            ResultSet results = statement.executeQuery();             
            
            while ( results.next() ){                
                int id = results.getInt("id");
                String text = results.getString("text");
                Timestamp timestamp = results.getTimestamp("timestamp");
                Integer user_id = results.getInt("user_id");
                int likes = results.getInt("likes");
                
                Tweet tweet = new Tweet(id, text, timestamp, user_id, likes);
                                
                tweets.add(tweet);
            }
            
            results.close();
            statement.close();
            connection.close();
        } catch ( Exception ex ){
            System.out.println(ex);
        }
        
        return tweets;
    }
    
    public static ArrayList<Tweet> getTweetsYouFollow(int id_request){
                
        ArrayList<Tweet> tweets = new ArrayList<>();
        
        try{
            Connection connection = DatabaseConnection.getConnection();

             String query = "select * from tweet "
                    + " inner join following on following.following_user_id = tweet.user_id"
                    + " where following.followed_by_user_id = ?";
            
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id_request);
            ResultSet results = statement.executeQuery(); 
            
            while ( results.next() ){
                int id = results.getInt("id");
                String text = results.getString("text");
                Timestamp timestamp = results.getTimestamp("timestamp");
                Integer user_id = results.getInt("user_id");
                int likes = results.getInt("likes");
                
                Tweet tweet = new Tweet(id, text, timestamp, user_id, likes);
                                
                tweets.add(tweet);
            }
            
            results.close();
            statement.close();
            connection.close();
            
        } catch ( Exception ex ){
            System.out.println(ex);
        }
   
        return tweets;
    }
    
    public static void likeTweet(Tweet tweet){
        try{            
            Connection connection = DatabaseConnection.getConnection();
                        
            String query = "update tweet set likes = ? "
                + " where id = ? ";
           
            PreparedStatement statement = connection.prepareStatement(query);
            
            statement.setInt(1, tweet.getLikes()); 
            statement.setInt(2, tweet.getId());       
            statement.execute();
            statement.close();
            connection.close();
        } catch ( Exception ex ){
            System.out.println(ex);
        }
    }
    
}
