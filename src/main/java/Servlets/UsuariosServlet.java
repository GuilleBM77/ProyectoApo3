/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlets;

import Modelo.GestionarUsuaiox;
import Modelo.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "UsuariosServlet", urlPatterns = {"/UsuariosServlet"})
public class UsuariosServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private GestionarUsuaiox gestionarUsuariox = new GestionarUsuaiox();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "registrar":
                registrarUsuario(request, response);
                break;
            case "editar":
                editarUsuario(request, response);
                break;
            case "delete":
                eliminarUsuario(request, response);
                break;
            default:
                listarUsuarios(request, response);
                break;
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        listarUsuarios(request, response);
    }

    // ==========================================================
    // MÉTODO: REGISTRAR USUARIO
    // ==========================================================
    private void registrarUsuario(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String id = request.getParameter("id");
            String nombre = request.getParameter("name");
            String direccion = request.getParameter("address");
            String comida = request.getParameter("producto"); // la comida seleccionada

            Usuario nuevo = new Usuario();
            nuevo.setCedula(id);
            nuevo.setNombre(nombre);
            nuevo.setDireccion(direccion);
            // reutilizamos 'correo' para guardar la comida seleccionada
            nuevo.setCorreo(comida);

            gestionarUsuariox.agregarUsuario(nuevo);

            request.getSession().setAttribute("mensaje", "Usuario registrado correctamente ✅");
            response.sendRedirect("UsuariosServlet?accion=listar");

        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("error", "Error al registrar usuario: " + e.getMessage());
            response.sendRedirect("registroUsuario.jsp");
        }
    }

    // ==========================================================
    // MÉTODO: EDITAR USUARIO
    // ==========================================================
    private void editarUsuario(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String id = request.getParameter("id");
            String nombre = request.getParameter("name");
            String direccion = request.getParameter("address");
            String comida = request.getParameter("producto");

            Usuario usuarioEditado = new Usuario();
            usuarioEditado.setCedula(id);
            usuarioEditado.setNombre(nombre);
            usuarioEditado.setDireccion(direccion);
            usuarioEditado.setCorreo(comida);

            boolean actualizado = gestionarUsuariox.editarUsuario(usuarioEditado);

            if (actualizado) {
                request.getSession().setAttribute("mensaje", "Usuario actualizado correctamente ✅");
            } else {
                request.getSession().setAttribute("error", "No se encontró el usuario a editar ⚠️");
            }

            response.sendRedirect("UsuariosServlet?accion=listar");

        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("error", "Error al editar usuario: " + e.getMessage());
            response.sendRedirect("UsuariosServlet?accion=listar");
        }
    }

    // ==========================================================
    // MÉTODO: ELIMINAR USUARIO
    // ==========================================================
    private void eliminarUsuario(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idEliminar = request.getParameter("id");
        gestionarUsuariox.eliminarUsuario(idEliminar);
        request.getSession().setAttribute("mensaje", "Usuario eliminado correctamente ❌");
        response.sendRedirect("UsuariosServlet?accion=listar");
    }

    // ==========================================================
    // MÉTODO: LISTAR USUARIOS
    // ==========================================================
    private void listarUsuarios(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("usuarios", gestionarUsuariox.listarUsuarios());
        request.getRequestDispatcher("adminUsuarios.jsp").forward(request, response);
    }
}