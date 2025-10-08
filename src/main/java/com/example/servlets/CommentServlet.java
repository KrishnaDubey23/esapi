package com.example.servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.owasp.esapi.ESAPI;

@WebServlet(name = "Comment", urlPatterns = {"/comment"})
public class CommentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String comment = request.getParameter("comment");
        if (comment == null) comment = "";

        String safeComment;
        try {
            safeComment = ESAPI.encoder().encodeForHTML(comment);
        } catch (Throwable t) {
            // Fallback: simple HTML escaping to avoid 500 errors
            safeComment = simpleEncode(comment);
        }

        request.setAttribute("safeComment", safeComment);
        request.setAttribute("rawComment", comment);
        request.getRequestDispatcher("/comment.jsp").forward(request, response);
    }

    private String simpleEncode(String input) {
        if (input == null) return "";
        StringBuilder sb = new StringBuilder(input.length() * 2);
        for (char c : input.toCharArray()) {
            switch (c) {
                case '&': sb.append("&amp;"); break;
                case '<': sb.append("&lt;"); break;
                case '>': sb.append("&gt;"); break;
                case '"': sb.append("&quot;"); break;
                case '\'': sb.append("&#x27;"); break;
                case '/': sb.append("&#x2F;"); break;
                default: sb.append(c);
            }
        }
        return sb.toString();
    }
}
