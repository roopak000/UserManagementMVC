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
		<h1 style="text-align: center; color: red" ">Welcome to Register Page</h1>
		<hr>   
		<form action="/users/register" method="post">
		    <label for="uname">Username:</label> 
			<input type="text" name="uname" required> <br> <br>
			
			<label for="email">Email:</label> 
			<input type="email" name="email" required> <br> <br>
			 
			<label for="password">Password:</label>
            <input type="password" name="password" required> <br> <br>
			
			<input type="radio" name="gender" value="Male"> Male
			<input type="radio" name="gender" value="Female"> Female <br> <br>
			
			<button type="submit">Register</button>
        </form> <br> <br>
		
		<a href="#/login">Already have an account? Login here</a>
	</div>
</body>
</html>
	