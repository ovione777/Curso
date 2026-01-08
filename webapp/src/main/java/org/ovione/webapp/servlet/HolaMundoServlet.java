package org.ovione.webapp.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@WebServlet("/parametros/hola-mundo")
public class HolaMundoServlet extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        LocalDateTime fecha = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd 'de' MMMM, yyyy", new Locale("es", "ES"));
        String fechaFormateada = fecha.format(formato);

        String nombreCompleto = "";
        if(request.getParameter("nombre") == null || request.getParameter("apellido") == null){
            nombreCompleto = "no existen los datos enviados";
        }else{
            nombreCompleto = request.getParameter("nombre") + " " + request.getParameter("apellido");
        }
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"es\">");
        out.println("<head>");
        out.println("<meta charset=\"UTF-8\">");
        out.println("<title>Hola Mundo</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Tarea 1 Servlet y envio de parametros</h1>");
        out.println("<h2>Hola mi nombre es: " + nombreCompleto +  "</h2>");
        out.println("<h3>la fecha actual es: " + fechaFormateada +  "</h2>");
        out.println("</body>");
        out.println("</html>");
        out.close();
    }
}
