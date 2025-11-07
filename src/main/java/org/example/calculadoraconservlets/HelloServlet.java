package org.example.calculadoraconservlets;

import java.io.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/calculadora")
public class HelloServlet extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        Integer num1 = Integer.parseInt(request.getParameter("num1"));
        Integer num2 = Integer.parseInt(request.getParameter("num2"));
        Integer suma= num1 + num2;
        Integer resta = num1 - num2;
        Integer multiplicacion = num1 * num2;
        Integer division = num1 / num2;

        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicacion: " + multiplicacion);
        System.out.println("Division: " + division);

        // html
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Operacion</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>La suma es: "+suma+"</h1>");
        out.println("<h2>La resta es: "+resta+"</h2>");
        out.println("<h2>La multiplicacion es: "+multiplicacion+"</h2>");
        out.println("<h2>La division es: "+division+"</h2>");
        out.println("</body>");
        out.println("</html>");
    }

}