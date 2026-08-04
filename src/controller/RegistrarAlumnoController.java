
package controller;


import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Alumno;
import model.NivelEscolar;
import model.TipoCurso;

@WebServlet("/registrarAlumno")
public class RegistrarAlumnoController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            String nombre = request.getParameter("nombre");
            String telefono = request.getParameter("telefono");
            String correo = request.getParameter("correo");
            NivelEscolar nivel = NivelEscolar.valueOf(request.getParameter("nivelEscolar"));
            String escuela = request.getParameter("escuela");
            TipoCurso curso = TipoCurso.valueOf(request.getParameter("TipoCurso"));
            String tutorNombre = request.getParameter("tutorNombre");
            String tutorTelefono = request.getParameter("tutorTelefono");
            String tutorCorreo = request.getParameter("tutorCorreo");

            Alumno alumno = new Alumno(nombre, telefono, correo, nivel, escuela, curso, tutorNombre, tutorTelefono, tutorCorreo);
            
            DataStore.listaAlumnos1.add(alumno);
            out.print("{\"success\": true, \"mensaje\": \"¡Alumno '" + alumno.getNombre() + "' registrado exitosamente!\"}");
        } catch (Exception e) {
            out.print("{\"success\": false, \"mensaje\": \"Error al registrar alumno: " + e.getMessage() + "\"}");
        }
        out.flush();
    }
}
