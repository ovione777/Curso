package org.ovione.webapp.cookieTarea4.Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@WebServlet("/cambiar-color")
public class CookieServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!req.getParameter("color").isBlank() && !(req.getParameter("color") == null)) {
            Cookie cookie = new Cookie("color",req.getParameter("color"));
            resp.addCookie(cookie);

        }
        resp.sendRedirect(req.getContextPath() + "/index.jsp");
    }

}
