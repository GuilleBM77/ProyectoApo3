<%@page import="java.util.LinkedList"%>
<%@page import="Modelo.Producto"%>
<%@page import="Modelo.GestionarProductos"%>
<%@include file="lib/header.jsp" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    LinkedList<Producto> productos = GestionarProductos.getListaProductos();
%>

<div class="container">
    <form method="post" action="UsuariosServlet">
        <input type="hidden" name="accion" value="registrar">

        <!-- Identificación -->
        <div class="form-group">
            <label>Identificación</label>
            <input type="text" class="form-control" name="id" placeholder="Identificación" required>
        </div>

        <!-- Nombre -->
        <div class="form-group">
            <label>Nombre</label>
            <input type="text" class="form-control" name="name" placeholder="Nombre" required>
        </div>

        <!-- Selección de comida -->
        <div class="form-group">
            <label>Seleccione una comida</label>
            <select class="form-select form-control" name="producto" required>
                <option value="">-- Seleccione una comida --</option>
                <% for (Producto p : productos) { %>
                    <option value="<%= p.getNombre() %>">
                        <%= p.getNombre() %> - $<%= p.getPrecio() %>
                    </option>
                <% } %>
            </select>
        </div>

        <!-- Dirección -->
        <div class="form-group">
            <label>Dirección</label>
            <input type="text" class="form-control" name="address" placeholder="Dirección" required>
        </div>

        <br>
        <button type="submit" class="btn btn-primary">Registrar</button>
        <a href="UsuariosServlet?accion=listar" class="btn btn-secondary">Ver Registros Guardados</a>
    </form>
</div>