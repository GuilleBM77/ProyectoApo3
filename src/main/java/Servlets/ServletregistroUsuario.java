/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servlets;

import Modelo.GestionarUsuarios;
import Modelo.Usuario;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "ServletregistroUsuario", urlPatterns = {"/ServletregistroUsuario"})
public class ServletregistroUsuario extends HttpServlet {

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
                // Guardar en SESIÓN
                HttpSession sesion = request.getSession();
                sesion.setAttribute("usuario", usuario);

                // VERIFICAR SI ES ADMIN
                if (usuario.getTipoUsuario().equalsIgnoreCase("admin")) {
                    response.sendRedirect("listaUsuarios.jsp");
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

            // Crear el nuevo usuario
         Usuario nuevo = new Usuario(
    nombre,          // nombre
    0,               // edad (si no la pides)
    id,              // cedula
    correo,          // correo
    "",              // direccion (vacío si no se usa)
    "usuario",       // tipoUsuario
    password,        // contraseña
    ""               // imagenPerfil
);


            // Guardar en archivo
            boolean registrado = gestor.agregarUsuario(nuevo);

            if (registrado) {
                response.getWriter().println("<script>alert('Usuario registrado correctamente'); window.location='login.jsp';</script>");
            } else {
                response.getWriter().println("<script>alert('Error al registrar el usuario'); window.location='registroUsuario.jsp';</script>");
            }
        }

    }
}
