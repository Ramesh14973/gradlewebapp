<html>
 
<head>
<title>Simple Web Application</title>
</head>
    <center>
<h1>Welcome to Spring Boot Login Page</h1>
 
<h2>Login To Proceed</h2>
 <font color="red">${errorMessage}</font>
<form method="post" action="/login">
    User Name : <input type="text" name="username" id="username" /><br><br>
    Password  : <input type="password" name="password" id="password" /><br><br>
    <input type="submit"/>
</form>
</center>
</body>
</html>