<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8" />
  <title>SQL Injection Demo</title>
</head>
<body>
  <h2>SQL Injection Demo (Educational)</h2>
  <p>This form is intentionally vulnerable. The username field is pre-filled with the classic payload that makes <em>WHERE</em> always true.</p>
  <form method="post" action="${pageContext.request.contextPath}/vuln-demo">
    <!-- Payload includes SQL comment suffix (-- ) to neutralize the trailing AND clause -->
    Username: <input type="text" name="username" value="' OR '1'='1' -- " size="40"/><br/>
    Password: <input type="password" name="password" value="anything" /><br/>
    <input type="submit" value="Submit (Vulnerable)" />
  </form>

  <p><a href="${pageContext.request.contextPath}/login.jsp">Back to Login</a></p>
</body>
</html>
