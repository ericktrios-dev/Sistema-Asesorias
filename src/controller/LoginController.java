package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Credenciales de prueba (puedes cambiarlas o validarlas desde una base de datos/archivo)
    private static final String USUARIO_VALIDO = "admin";
    private static final String PASSWORD_VALIDO = "12345";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String user = request.getParameter("usuario");
        String pass = request.getParameter("password");

        PrintWriter out = response.getWriter();

        if (USUARIO_VALIDO.equals(user) && PASSWORD_VALIDO.equals(pass)) {
            // Guarda la sesión del usuario si es necesario
            request.getSession().setAttribute("usuarioLogueado", user);
            out.print("{\"success\": true, \"mensaje\": \"Acceso concedido\"}");
        } else {
            out.print("{\"success\": false, \"mensaje\": \"Usuario o contraseña incorrectos\"}");
        }
        out.flush();
    }
}
