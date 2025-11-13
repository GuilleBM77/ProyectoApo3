
<%@page import="java.util.LinkedList"%>
<%@page import="Modelo.Producto"%>
<%@page import="Modelo.GestionarProductos"%>
<%@ include file="lib/header.jsp" %>

<!DOCTYPE html>

<html lang="es">

    <head>
        <meta charset="UTF-8">
        <title>Catálogo de Productos | Food Xpress</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="styles/catalogo.css" rel="stylesheet" type="text/css">
    </head>
    <body>
        <h1>Bienvenido al Catálogo de Productos ?</h1>
        <p>Usuario logueado correctamente.</p>
        <header>
            <h1>Catálogo de Productos</h1>


            <a href="login.jsp" class="logout-btn">Cerrar sesión</a>
        </header>

        <section class="productos">
            <div class="card">
                <img src="https://i.pinimg.com/736x/91/31/c7/9131c729d733bd3ac5eb73b87f13ab12.jpg" alt="Producto 1">
                <h3>Hamburguesa</h3>
                <p>$25.000</p>
                <button type="submit" class="btn btn-success" onclick="alert('ORDEN RECIBIDA CORRECTAMENTE')">
                    Agregar al carrito
                </button>
            </div>
            <div class="card">
                <img src="https://png.pngtree.com/png-vector/20241123/ourmid/pngtree-loaded-hot-dog-with-savory-toppings-png-image_14549006.png" alt="Producto 2">
                <h3>Perro Caliente</h3>
                <p>$15.000</p>
                <button type="submit" class="btn btn-success" onclick="alert('ORDEN RECIBIDA CORRECTAMENTE')">
                    Agregar al carrito
                </button>
            </div>
            <div class="card">
                <img src="https://www.foodandwine.com/thmb/iJw7N_NfcPpd-EB8rpYbzrkSFIM=/1500x0/filters:no_upscale():max_bytes(150000):strip_icc()/tomato-mozzarella-pizza-FT-RECIPE0725-e7244e979c504188a049623668c15b2e.jpg" alt="Producto 3">
                <h3>Pizza</h3>
                <p>$30.000</p>
                <button type="submit" class="btn btn-success" onclick="alert('ORDEN RECIBIDA CORRECTAMENTE')">
                    Agregar al carrito
                </button>
            </div>
            <div class="card">
                <img src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQekN-g4N2xpZat4jLcGSLWbsVcbn5LskwvRw&s" alt="Producto 3">
                <h3>Salchipapa</h3>
                <p>$25.000</p>
                <button type="submit" class="btn btn-success" onclick="alert('ORDEN RECIBIDA CORRECTAMENTE')">
                    Agregar al carrito
                </button>
            </div>
            <div class="card">
                <img src="https://premier.com.co/wp-content/uploads/2024/04/empanadas-antioquenas.webp" alt="Producto 3">
                <h3>Empanadas x20</h3>
                <p>$10.000</p>
                <button type="submit" class="btn btn-success" onclick="alert('ORDEN RECIBIDA CORRECTAMENTE')">
                    Agregar al carrito
                </button>
            </div>
        </section>
    </body>
</html>
