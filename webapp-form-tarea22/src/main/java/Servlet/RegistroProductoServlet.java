package Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/crear")
public class  RegistroProductoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HashMap<String, String> errores = new HashMap<>();
        String nombre = "";
        int precio = 0;
        String fabricante = "";
        String categoria = "";
        if (req.getParameter("nombre").isBlank() || req.getParameter("nombre") == null) {
            errores.put("nombre","El nombre no puede ser vacío");
        } else {
            nombre = req.getParameter("nombre");
        }
        precio = validarNumero(req.getParameter("precio"));
        if (precio == -1) {
            errores.put("precio","el precio no puede ser vacío y tiene que ser un entero");
        }
        if (req.getParameter("fabricante").isBlank() || req.getParameter("fabricante") == null) {
            errores.put("fabricante","El fabricante no puede ser vacío");
        } else {
            fabricante = req.getParameter("fabricante");
        }
        if (req.getParameter("categoria") == null ||  req.getParameter("categoria").isBlank()) {
            errores.put("categoria","La categoría no puede ser vacía");
        } else {
            categoria = req.getParameter("categoria");
        }
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"es\">");
        out.println("<head>");
        out.println("<meta charset=\"UTF-8\">");
        out.println("<title>Hola Mundo</title>");
        out.println("</head>");
        out.println("<body>");
        if (errores.size() <= 0) {
            out.println("<ul>");
            out.println("<li>" + nombre + "</li>");
            out.println("<li>" + precio + "</li>");
            out.println("<li>" + fabricante + "</li>");
            out.println("<li>" + categoria + "</li>");
            out.println("</ul>");
            out.println("</body>");
            out.println("</html>");
            out.close();
        } else {

            req.setAttribute("errores",errores);
            getServletContext().getRequestDispatcher("/index.jsp").forward(req,resp);
        }


    }

    private int validarNumero(String texto) {
        int valorNumerico = 0;
        try {
            valorNumerico = Integer.parseInt(texto);
        } catch (Exception e) {
            valorNumerico = -1;
        }
        return valorNumerico;
    }
}
