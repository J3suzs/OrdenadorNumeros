package com.example.demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "miServlet", urlPatterns = "/formulario")
public class MiServlet extends HttpServlet {

    public MiServlet() {
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Ordenador</title>");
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
        out.println("gap: 10px;");
        out.println("padding-left: 2em;");
        out.println("padding-right: 2em;");
        out.println("padding-bottom: 0.4em;");
        out.println("background-color: #171717;");
        out.println("border-radius: 25px;");
        out.println("transition: .4s ease-in-out;");
        out.println("}");
        out.println(".form:hover {");
        out.println("transform: scale(1.05);");
        out.println("border: 1px solid black;");
        out.println("}");
        out.println("#heading {");
        out.println("text-align: center;");
        out.println("margin: 2em;");
        out.println("color: rgb(255, 255, 255);");
        out.println("font-size: 1.2em;");
        out.println("}");
        out.println(".field {");
        out.println("display: flex;");
        out.println("align-items: center;");
        out.println("justify-content: center;");
        out.println("gap: 0.5em;");
        out.println("border-radius: 25px;");
        out.println("padding: 0.6em;");
        out.println("border: none;");
        out.println("outline: none;");
        out.println("color: white;");
        out.println("background-color: #171717;");
        out.println("box-shadow: inset 2px 5px 10px rgb(5, 5, 5);");
        out.println("}");
        out.println(".input-icon {");
        out.println("height: 1.3em;");
        out.println("width: 1.3em;");
        out.println("fill: white;");
        out.println("}");
        out.println(".input-field {");
        out.println("background: none;");
        out.println("border: none;");
        out.println("outline: none;");
        out.println("width: 100%;");
        out.println("color: #d3d3d3;");
        out.println("font-size: 16px;");
        out.println("}");
        out.println(".input-field::placeholder {");
        out.println("color: #888;");
        out.println("}");
        out.println(".form .btn {");
        out.println("display: flex;");
        out.println("justify-content: center;");
        out.println("flex-direction: row;");
        out.println("margin-top: 2.5em;");
        out.println("margin-bottom: 2em;");
        out.println("}");
        out.println(".button1 {");
        out.println("padding: 0.5em;");
        out.println("padding-left: 2em;");
        out.println("padding-right: 2em;");
        out.println("border-radius: 5px;");
        out.println("border: none;");
        out.println("outline: none;");
        out.println("transition: .4s ease-in-out;");
        out.println("background-color: #252525;");
        out.println("color: white;");
        out.println("cursor: pointer;");
        out.println("font-size: 16px;");
        out.println("}");
        out.println(".button1:hover {");
        out.println("background-color: #667eea;");
        out.println("color: white;");
        out.println("}");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<form class='form' action='ordenar' method='post'>");
        out.println("<p id='heading'>Ordenador</p>");
        for (int i = 1; i <= 5; i++) {
            out.println("<div class='field'>");
            out.println("<svg class='input-icon' xmlns='http://www.w3.org/2000/svg' width='16' height='16' fill='currentColor' viewBox='0 0 16 16'>");
            out.println("<path d='M12.136.326A1.5 1.5 0 0 1 14 1.78V3h.5A1.5 1.5 0 0 1 16 4.5v9a1.5 1.5 0 0 1-1.5 1.5h-13A1.5 1.5 0 0 1 0 13.5v-9a1.5 1.5 0 0 1 1.432-1.499L12.136.326zM5.562 3H13V1.78a.5.5 0 0 0-.621-.484L5.562 3zM1.5 4a.5.5 0 0 0-.5.5v9a.5.5 0 0 0 .5.5h13a.5.5 0 0 0 .5-.5v-9a.5.5 0 0 0-.5-.5h-13z'/>");
            out.println("</svg>");
            out.println("<input autocomplete='off' placeholder='Numero " + i + "' class='input-field' type='number' name='numero" + i + "' required>");
            out.println("</div>");
        }
        out.println("<div class='btn'>");
        out.println("<button class='button1' type='submit'>Ordenar Numeros</button>");
        out.println("</div>");
        out.println("</form>");
        out.println("</body>");
        out.println("</html>");
    }
}