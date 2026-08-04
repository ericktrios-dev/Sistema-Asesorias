package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Grupo;
import model.TipoCurso;

@WebServlet("/crearGrupo")
public class CrearGrupoController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            String idGrupo = request.getParameter("idGrupo");
            String nombreGrupo = request.getParameter("nombreGrupo");
            TipoCurso tipoCurso = TipoCurso.valueOf(request.getParameter("tipoCurso"));

            Grupo grupo = new Grupo(idGrupo, nombreGrupo, tipoCurso);
            
            DataStore.listaGrupos.add(grupo);

            out.print("{\"success\": true, \"mensaje\": \"¡Grupo '" + grupo.getNombreGrupo() + "' creado exitosamente!\"}");
        } catch (Exception e) {
            out.print("{\"success\": false, \"mensaje\": \"Error al crear grupo: " + e.getMessage() + "\"}");
        }
        out.flush();
    }
}
