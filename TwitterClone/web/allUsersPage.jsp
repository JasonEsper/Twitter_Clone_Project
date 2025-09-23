<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>All Users</title>
    </head>
    <body>
        <h1>All Users</h1>
        <br>
        <a href="MainMenu">Home</a> |
        <a href="Profile">My Profile</a> |
        <a href="AllUsers">View All Users</a>
        <br>
        <br>
        <br>
         
        <c:forEach var="user" items="${allUsers}">
            <a href="Profile?userId=${user.id}">${user.username}</a>
        <c:choose>
            <c:when test="${user.followed}">
                <form action="UnfollowUser" method="post" style="display:inline;">
                    <input type="hidden" name="userId" value="${user.id}" />
                    <input type="submit" value="Unfollow" />
                </form>
            </c:when>
            <c:otherwise>
                <form action="FollowUser" method="post" style="display:inline;">
                    <input type="hidden" name="userId" value="${user.id}" />
                    <input type="submit" value="Follow" />
                </form>
            </c:otherwise>
        </c:choose>
        <br>
        </c:forEach>
        
        <br>
        <br>
        
        <h1>All Tweets</h1>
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
                <input type="hidden" name="tweetId" value="${tweet.id}" />
                <input type="submit" value="Like" />
            </form>
            <br>
            <br>
        </c:forEach>
            
    </body>
</html>
