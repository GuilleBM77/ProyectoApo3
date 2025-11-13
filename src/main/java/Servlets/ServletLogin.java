package Servlets;

import Modelo.GestionarUsuarios;
import Modelo.Usuario;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "ServletLogin", urlPatterns = {"/ServletLogin"})
public class ServletLogin extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        String ruta = getServletContext().getRealPath("/data/usuarios.txt");
        GestionarUsuarios gestor = new GestionarUsuarios(ruta);

        if ("login".equals(accion)) {
            String correo = request.getParameter("correo");
            String password = request.getParameter("contrasena");

            Usuario usuario = gestor.buscarPorCorreoYPassword(correo, password);

            if (usuario != null) {
                HttpSession sesion = request.getSession();
                sesion.setAttribute("usuario", usuario);
                

                if (usuario.getTipoUsuario().equalsIgnoreCase("admin")) {
                    response.sendRedirect("adminUsuarios.jsp");
                } else {
                    response.sendRedirect("catalogoProductos.jsp");
                }
            } else {
                response.getWriter().println("<script>alert('Credenciales incorrectas'); window.location='login.jsp';</script>");
            }
        }

        if ("registrar".equals(accion)) {
            String id = request.getParameter("id");
            String nombre = request.getParameter("nombre");
            String correo = request.getParameter("correo");
            String password = request.getParameter("contrasena");

            Usuario nuevo = new Usuario();
            nuevo.setCedula(id);
            nuevo.setNombre(nombre);
            nuevo.setCorreo(correo);
            nuevo.setPassword(password);
            nuevo.setTipoUsuario("usuario");

            gestor.agregarUsuario(nuevo);

            response.getWriter().println("<script>alert('Usuario registrado correctamente'); window.location='login.jsp';</script>");
        }
        
    }
}
