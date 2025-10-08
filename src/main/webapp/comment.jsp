<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Comment Page</title>
</head>
<body>
  <h2>Leave a Comment</h2>
  <form method="post" action="${pageContext.request.contextPath}/comment">
    <textarea name="comment" rows="4" cols="50"></textarea><br>
    <input type="submit" value="Post Comment">
  </form>

  <%
    String safeComment = (String) request.getAttribute("safeComment");
    if (safeComment != null) {
  %>
    <h3>Last Comment:</h3>
    <p><%= safeComment %></p>
  <%
    }
  %>

  <br><a href="${pageContext.request.contextPath}/login.jsp">Back to Login Page</a>
</body>
</html>
