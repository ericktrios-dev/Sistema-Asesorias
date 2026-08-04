package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Alumno;

@WebServlet("/capturarPago")
public class CapturarPagoController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            int indexAlumno = Integer.parseInt(request.getParameter("indexAlumno"));
            double monto = Double.parseDouble(request.getParameter("monto"));
            var concepto = request.getParameter("concepto");

            Alumno alumno = DataStore.listaAlumnos1.get(indexAlumno);

            out.print("{\"success\": true, \"mensaje\": \"¡Pago de $" + monto + " registrado correctamente para " + alumno.getNombre() + "!\"}");
        } catch (Exception e) {
            out.print("{\"success\": false, \"mensaje\": \"Error al registrar pago: " + e.getMessage() + "\"}");
        }
        out.flush();
    }
}
