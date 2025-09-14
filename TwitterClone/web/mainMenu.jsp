<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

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
         <a href="AllUsersPage">View All Users</a>
         <br>
         <br>
         <br>
         
         <h2>What's happening?</h2>
         <form action="CreateTweet" method="post">                     
            <input type="text" name="text"/>
            <br>
            <input type="hidden" name="action" value="createTweet"/>            
            <br>
            <input type="submit" value="Tweet"/>
        </form>  
        <br>
         
        <h2>All Tweets</h2>
        <c:forEach var="tweet" items="${tweets}">
            User: ${tweet.user_id}
            <br>
            ${tweet.text}
            <br>
            Likes: ${tweet.likes}
            <br>
            <form action="LikeTweet" method="post" style="display:inline;">
                <input type="hidden" name="tweetId" value="${tweet.id}" />
                <input type="submit" value="Like" />
            </form>
            <br>
            <br>
        </c:forEach>
         
    </body>
</html>
