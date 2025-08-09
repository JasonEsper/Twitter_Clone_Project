<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login</title>
    </head>
    <body>
        <h2>Login</h2>
        
        <form action="Twitter" method="post">
            <label>User Name</label>
            <input type="text" name="username"/><br>
            <label>Password</label>
            <input type="password" name="password"/><br>
            <input type="hidden" name="action" value="login"/>
            <input type="submit" value="Login"/>
        </form>
        
        <h2>Register</h2>
        <form action="Twitter" method="post">
            <label>User Name</label>
            <input type="text" name="username"/><br>
            <label>Password</label>
            <input type="password" name="password"/><br>
            <input type="hidden" name="action" value="register"/>
            <input type="submit" value="Register"/>
        </form>
    </body> //Maybe add option to create a new user on this page.
</html>
