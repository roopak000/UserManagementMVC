<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login page</title>
</head>
<body>

	<div style="text-align: center;">
		<h1 style="text-align: center; color: red" ">Welcome to Login Page</h1>
		<hr>   
		<form action="/users/login-check" method="post">
		    <label for="username">Username:</label> 
			<input type="text" name="uname" required> <br> <br> 
			<label for="password">Password:</label>
            <input type="password" name="password" required> <br> <br> 
			
			<button type="submit">Login</button>
        </form> <br> <br>
		
		<a href="/users/register">Register here</a> <br> <br>
	</div>
</body>
</html>
	