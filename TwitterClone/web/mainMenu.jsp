<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Main Menu</title>
    </head>
    <body>
        <h1>Main Menu</h1>
        
         <h2>Welcome ${username}!</h2>
         
         <br>
         <a href="Profile">My Profile</a>
         <br>
         <br>
         <br>
         
         <form action="CreateTweet" method="post">            
                        
            <label>What's happening?</label>
            <br>
            <input type="text" name="text"/>
            <br>
            <input type="hidden" name="action" value="CreateTweet"/>            
            <br>
            <input type="submit" value="Tweet"/>

        </form>  
    </body>
</html>
