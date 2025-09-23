<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Your Profile</title>
    </head>
    <body>
        
        <h2>${username}'s Profile</h2>
        <br>
        <a href="MainMenu">Home</a> |
        <a href="Profile">My Profile</a> |
        <a href="AllUsers">View All Users</a>
        <br>
        <br>
        <br>
        
        <c:if test="${(filename != null)}">
            <img src="GetImage?username=${username}" style="max-width: 200px;"/>
        </c:if>
            
        <h3>Upload a profile picture below.</h3>
        <form action="Upload" method="post" enctype="multipart/form-data">
            <div id="data">
                <input type="file" accept="image/*" name="file">
            </div>
            <div id="buttons">
                <label>&nbsp;</label>
                <input type="submit" value="Upload"><br>
            </div>
        </form>
        <br>
        
        <h3>${username}'s Tweets</h3>
        <c:forEach var="tweet" items="${tweets}">
            ${tweet.text}
            <br>
            <c:if test="${not empty tweet.filename}">
                <img src="GetTweetImage?id=${tweet.id}" style="max-width: 200px;">
                <br>
            </c:if>
                Likes: ${tweet.likes}
                <br>
                <br>
        </c:forEach>
        
    </body>
</html>
