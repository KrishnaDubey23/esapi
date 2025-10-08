package com.example.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.owasp.esapi.ESAPI;

@WebServlet(name = "SecureLogin", urlPatterns = {"/secure-login"})
public class SecureLoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try (Connection conn = DatabaseUtil.getConnection()) {

            String sql = "SELECT * FROM users WHERE username=? AND password_hash=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Regenerate session to prevent session fixation
                javax.servlet.http.HttpSession oldSession = request.getSession(false);
                java.util.Map<String,Object> attrs = new java.util.HashMap<>();
                if (oldSession != null) {
                    java.util.Enumeration<String> names = oldSession.getAttributeNames();
                    while (names.hasMoreElements()) {
                        String n = names.nextElement();
                        attrs.put(n, oldSession.getAttribute(n));
                    }
                    oldSession.invalidate();
                }
                javax.servlet.http.HttpSession newSession = request.getSession(true);
                for (java.util.Map.Entry<String,Object> e : attrs.entrySet()) newSession.setAttribute(e.getKey(), e.getValue());

                // Set secure cookie flags for session cookie
                javax.servlet.http.Cookie sid = new javax.servlet.http.Cookie("JSESSIONID", newSession.getId());
                sid.setHttpOnly(true);
                // In production, set secure to true when using HTTPS
                sid.setSecure(false);
                sid.setPath(request.getContextPath());
                response.addCookie(sid);

                out.println("<h2>Secure Login Successful! Welcome, "
                        + ESAPI.encoder().encodeForHTML(rs.getString("username")) + "</h2>");
            } else {
                out.println("<h2>Login Failed</h2>");
            }

            rs.close();
            ps.close();
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
