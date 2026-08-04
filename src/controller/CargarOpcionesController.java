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

@WebServlet("/obtenerOpciones")
public class CargarOpcionesController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        StringBuilder json = new StringBuilder("{ \"alumnos\": [");
        for (int i = 0; i < DataStore.listaAlumnos1.size(); i++) {
            Alumno a = DataStore.listaAlumnos1.get(i);
            json.append(String.format("{\"index\": %d, \"nombre\": \"%s (%s)\"}", i, a.getNombre(), a.getNivelEscolar()));
            if (i < DataStore.listaAlumnos1.size() - 1) json.append(",");
        }
        json.append("], \"grupos\": [");
        for (int i = 0; i < DataStore.listaGrupos.size(); i++) {
            Grupo g = DataStore.listaGrupos.get(i);
            json.append(String.format("{\"index\": %d, \"nombre\": \"%s - %s\"}", i, g.getIdGrupo(), g.getNombreGrupo()));
            if (i < DataStore.listaGrupos.size() - 1) json.append(",");
        }
        json.append("]}");

        out.print(json.toString());
        out.flush();
    }
}
