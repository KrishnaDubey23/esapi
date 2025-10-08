ESAPI demo webapp

This is a minimal Maven WAR demonstrating two login flows and a comment servlet.

How to build:

mvn package

Deploy the produced WAR (target/esapi-demo.war) to any Servlet 3.1+ container (Tomcat, Jetty).

Notes:
- The project includes example ESAPI and validation properties under src/main/resources.
- The "VulnerableLoginServlet" is intentionally insecure and provided for educational demonstration only.
- The "SecureLoginServlet" demonstrates input validation and safer session cookie handling (example only).
