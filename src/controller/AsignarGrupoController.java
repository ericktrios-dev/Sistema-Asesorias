package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Alumno;
import model.Grupo;

@WebServlet("/asignarGrupo")
public class AsignarGrupoController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            int indexAlumno = Integer.parseInt(request.getParameter("indexAlumno"));
            int indexGrupo = Integer.parseInt(request.getParameter("indexGrupo"));

            Alumno alumno = DataStore.listaAlumnos1.get(indexAlumno);
            Grupo grupo = DataStore.listaGrupos.get(indexGrupo);

            AsignadorGrupo asignador = new AsignadorGrupo();
            boolean exito = asignador.asignarAlumnoAGrupo(alumno, grupo);

            if (exito) {
                out.print("{\"success\": true, \"mensaje\": \"Alumno " + alumno.getNombre() + " asignado al grupo " + grupo.getNombreGrupo() + " correctamente.\"}");
            } else {
                out.print("{\"success\": false, \"mensaje\": \"No se pudo asignar: El nivel escolar del alumno no es compatible con este grupo.\"}");
            }
        } catch (Exception e) {
            out.print("{\"success\": false, \"mensaje\": \"Error en asignación: " + e.getMessage() + "\"}");
        }
        out.flush();
    }
}