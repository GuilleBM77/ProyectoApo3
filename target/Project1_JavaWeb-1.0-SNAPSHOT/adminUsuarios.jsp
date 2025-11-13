<%@page import="Modelo.GestionarUsuaiox"%>
<%@page import="java.util.LinkedList"%>
<%@page import="Modelo.Usuario"%>
<%@page import="Modelo.GestionarUsuarios"%>
<%@include file="lib/header.jsp" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <title>Administración de Usuarios</title>
    </head>
    <body>
        <div class="container mt-4">
            <h2>Usuarios Registrados</h2>

            <!-- Buscador -->
            <form class="mb-3" method="post" action="UsuariosServlet">
                <div class="input-group">
                    <input type="text" name="cedula"
                           value="<%= request.getParameter("cedula") != null ? request.getParameter("cedula") : ""%>"
                           class="form-control" placeholder="Buscar por cédula...">
                    <button class="btn btn-primary" type="submit">Buscar</button>
                </div>
            </form>

            <a href="registroUsuario.jsp" class="btn btn-success mb-3">Agregar Usuario</a>

            <table class="table table-bordered table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>Cédula</th>
                        <th>Nombre</th>
                        <th>Dirección</th>
                        <th>Comida Seleccionada</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        LinkedList<Usuario> lista = GestionarUsuaiox.getListaUsuarios();

                        String codU = request.getParameter("cedula");
                        if (codU != null && !codU.isEmpty()) {
                            lista.removeIf(u -> !u.getCedula().contains(codU));
                        }

                        for (Usuario u : lista) {
                    %>
                    <tr>
                        <td><%= u.getCedula()%></td>
                        <td><%= u.getNombre()%></td>
                        <td><%= u.getDireccion()%></td>
                        <td><%= u.getCorreo()%></td> <!-- usamos correo como "comida" -->
                        <td>
                            <!-- Botón eliminar -->
                            <form action="UsuariosServlet" method="post" style="display:inline;">
                                
                                <input type="hidden" name="accion" value="delete">
                                <input type="hidden" name="id" value="<%= u.getCedula()%>">
                                <button onclick="return confirm('¿Eliminar este usuario?')" class="btn btn-danger btn-sm">
                                    Eliminar
                                </button>
                                 </form>
                               
                                
                                <button class="btn btn-warning btn-sm" data-bs-toggle="modal" data-bs-target="#editar<%= u.getCedula()%>">
                                    Editar
                                </button>
                                 <!-- Modal editar -->
                                <div class="modal fade" id="editar<%= u.getCedula()%>" tabindex="-1" aria-hidden="true">
                                    <div class="modal-dialog">
                                        <div class="modal-content">
                                            <form action="UsuariosServlet" method="post">
                                                <div class="modal-header">
                                                    <h5 class="modal-title">Editar Usuario</h5>
                                                    <button class="btn-close" data-bs-dismiss="modal"></button>
                                                </div>
                                                <div class="modal-body">
                                                    <input type="hidden" name="accion" value="editar">
                                                    <input type="hidden" name="id" value="<%= u.getCedula()%>">

                                                    <div class="mb-3">
                                                        <label>Nombre</label>
                                                        <input class="form-control" name="name" value="<%= u.getNombre()%>">
                                                    </div>

                                                    <div class="mb-3">
                                                        <label>Dirección</label>
                                                        <input class="form-control" name="address" value="<%= u.getDireccion()%>">
                                                    </div>

                                                    <div class="mb-3">
                                                        <label>Comida Seleccionada</label>
                                                        <input class="form-control" name="producto" value="<%= u.getCorreo()%>">
                                                    </div>
                                                </div>

                                                <div class="modal-footer">
                                                    <button class="btn btn-primary">Guardar Cambios</button>
                                                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cerrar</button>
                                                </div>
                                            </form>
                                        </div>
                                    </div>
                                </div>
                           
                        </td>
                    </tr>
                    <% }%>
                </tbody>
            </table>
        </div>

        <%@include file="lib/footer.jsp" %>
    </body>
</html>