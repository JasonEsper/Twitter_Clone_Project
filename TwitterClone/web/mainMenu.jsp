<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Discount Twitter</title>
    </head>
    <body>
         <h1>Home</h1>
         <br>
         <a href="MainMenu">Home</a> |
         <a href="Profile">My Profile</a> |
         <a href="AllUsers">View All Users</a>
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
         
        <h2>Post A Picture</h2> 
        <form action="PostPic" method="post" enctype="multipart/form-data">
            <div id="data">
                <input type="file" accept="image/*" name="file">
            </div>
            <div id="buttons">
                <label>&nbsp;</label>
                <input type="submit" value="Tweet"><br>
            </div>
        </form>
         
        <br>
         
        <h1>Tweets From People You Follow</h1>
        <c:forEach var="tweet" items="${tweets}">
            User: ${tweet.user_id}
            <br>
            ${tweet.text}
            <br>
            <c:if test="${not empty tweet.filename}">
                <img src="GetTweetImage?id=${tweet.id}" style="max-width: 200px;">
            </c:if>
            <br>
            Likes: ${tweet.likes}
            <br>
            <form action="LikeTweet" method="post" style="display:inline;">
                <input type="hidden" name="tweetId" value="${tweet.id}"/>
                <input type="submit" value="Like"/>
            </form>
            <br>
            <br>
        </c:forEach>
         
    </body>
</html>
