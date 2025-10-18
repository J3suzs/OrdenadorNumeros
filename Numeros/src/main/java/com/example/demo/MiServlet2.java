package com.example.demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "miServlet2", urlPatterns = "/ordenar")
public class MiServlet2 extends HttpServlet {

    public MiServlet2() {
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        String num1 = req.getParameter("numero1");
        String num2 = req.getParameter("numero2");
        String num3 = req.getParameter("numero3");
        String num4 = req.getParameter("numero4");
        String num5 = req.getParameter("numero5");        
        int numero1 = Integer.parseInt(num1);
        int numero2 = Integer.parseInt(num2);
        int numero3 = Integer.parseInt(num3);
        int numero4 = Integer.parseInt(num4);
        int numero5 = Integer.parseInt(num5);        
        int[] misNumeros = new int[5];
        misNumeros[0] = numero1;
        misNumeros[1] = numero2;
        misNumeros[2] = numero3;
        misNumeros[3] = numero4;
        misNumeros[4] = numero5;      
        OrdenarNumeros ordenador = new OrdenarNumeros();        
        int[] numerosOrdenados = ordenador.ordenarNumeros(misNumeros);
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Resultado</title>");
        out.println("<style>");
        out.println("body {");
        out.println("display: flex;");
        out.println("justify-content: center;");
        out.println("align-items: center;");
        out.println("min-height: 100vh;");
        out.println("background: white;");
        out.println("margin: 0;");
        out.println("font-family: Arial, sans-serif;");
        out.println("}");
        out.println(".form {");
        out.println("display: flex;");
        out.println("flex-direction: column;");
        out.println("gap: 20px;");
        out.println("padding: 2em;");
        out.println("background-color: #171717;");
        out.println("border-radius: 25px;");
        out.println("transition: .4s ease-in-out;");
        out.println("min-width: 400px;");
        out.println("}");
        out.println(".form:hover {");
        out.println("transform: scale(1.05);");
        out.println("border: 1px solid black;");
        out.println("}");
        out.println("#heading {");
        out.println("text-align: center;");
        out.println("margin: 1em 0;");
        out.println("color: rgb(255, 255, 255);");
        out.println("font-size: 1.5em;");
        out.println("}");
        out.println(".resultado-box {");
        out.println("background-color: #252525;");
        out.println("border-radius: 15px;");
        out.println("padding: 1.5em;");
        out.println("box-shadow: inset 2px 5px 10px rgb(5, 5, 5);");
        out.println("}");
        out.println(".resultado-titulo {");
        out.println("color: #667eea;");
        out.println("font-size: 1.1em;");
        out.println("margin-bottom: 10px;");
        out.println("text-align: center;");
        out.println("}");
        out.println(".numeros {");
        out.println("color: #d3d3d3;");
        out.println("font-size: 1.3em;");
        out.println("text-align: center;");
        out.println("letter-spacing: 2px;");
        out.println("}");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='form'>");
        out.println("<p id='heading'>Numeros ordenados</p>");
        out.println("<div class='resultado-box'>");
        out.println("<div class='resultado-titulo'>Numeros Originales</div>");
        out.println("<div class='numeros'>");
        out.println(numero1 + " - " + numero2 + " - " + numero3 + " - " + numero4 + " - " + numero5);
        out.println("</div>");
        out.println("</div>");
        out.println("<div class='resultado-box'>");
        out.println("<div class='resultado-titulo'>Numeros Ordenados</div>");
        out.println("<div class='numeros'>");
        out.println(numerosOrdenados[0] + " - " + numerosOrdenados[1] + " - " + numerosOrdenados[2] + " - " + numerosOrdenados[3] + " - " + numerosOrdenados[4]);
        out.println("</div>");
        out.println("</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}