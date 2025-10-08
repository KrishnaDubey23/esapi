<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Login Page</title>
</head>
<body>
  <h2>Vulnerable Login</h2>
  <form method="post" action="${pageContext.request.contextPath}/vuln-login">
    Username: <input type="text" name="username"><br>
    Password: <input type="password" name="password"><br>
    <input type="submit" value="Login">
  </form>

  <hr>

  <h2>Secure Login</h2>
  <form method="post" action="${pageContext.request.contextPath}/secure-login">
    Username: <input type="text" name="username"><br>
    Password: <input type="password" name="password"><br>
    <input type="submit" value="Login Securely">
  </form>

  <br><a href="${pageContext.request.contextPath}/comment.jsp">Go to Comment Page</a>
  <br><a href="${pageContext.request.contextPath}/vuln-demo">SQL Injection Demo (intentional)</a>
</body>
</html>
