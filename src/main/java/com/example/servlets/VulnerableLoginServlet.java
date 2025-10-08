package com.example.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.owasp.esapi.ESAPI;

@WebServlet(name = "VulnerableLogin", urlPatterns = {"/vulnerable-login"})
public class VulnerableLoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("text/html;charset=UTF-8");

        try (Connection conn = DatabaseUtil.getConnection()) {

            // Use parameterized queries to prevent SQL injection
            String sql = "SELECT * FROM users WHERE username = ? AND password_hash = ?";
            try (java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, username);
                ps.setString(2, password);
                try (ResultSet rs = ps.executeQuery()) {
                    PrintWriter out = response.getWriter();
                    if (rs.next()) {
                        out.println("<h2>Login Successful! Welcome, " + ESAPI.encoder().encodeForHTML(rs.getString("username")) + "</h2>");
                    } else {
                        out.println("<h2>Login Failed</h2>");
                    }
                }
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
