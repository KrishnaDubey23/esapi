package com.example.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.owasp.esapi.ESAPI;

/**
 * Educational demo servlet that intentionally uses concatenated SQL to show SQL Injection.
 * DO NOT use this pattern in production. Intended for demonstration only.
 */
@WebServlet(name = "VulnerableLoginDemo", urlPatterns = {"/vuln-demo"})
public class VulnerableLoginDemoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/vuln-demo.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        resp.setContentType("text/html;charset=UTF-8");
        try (Connection conn = DatabaseUtil.getConnection(); Statement stmt = conn.createStatement()) {
            // Intentionally vulnerable concatenated SQL for demo
            String query = "SELECT username FROM users WHERE username='" + username + "' AND password_hash='" + password + "'";
            try (ResultSet rs = stmt.executeQuery(query)) {
                PrintWriter out = resp.getWriter();
                out.println("<h2>Vulnerable Demo - Executed Query</h2>");
                out.println("<pre>" + ESAPI.encoder().encodeForHTML(query) + "</pre>");
                out.println("<h3>Results:</h3>");
                out.println("<ul>");
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    out.println("<li>" + ESAPI.encoder().encodeForHTML(rs.getString("username")) + "</li>");
                }
                if (!found) out.println("<li>(no rows)</li>");
                out.println("</ul>");
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
