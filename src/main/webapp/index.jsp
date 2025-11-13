<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Food Xpress | Inicio</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet"
          integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <link href="styles/style.css" rel="stylesheet" type="text/css">
</head>
<body>

    <%@include file="lib/header.jsp" %>

    <div class="text-center mt-5">
        <img src="images/banner.png" alt="banner principal" class="img-fluid mb-4" style="max-width: 500px;">
        <h1 class="text-danger">Bienvenido a Food Xpress 🍔</h1>
        <p class="lead">Disfruta del mejor sabor de la comida rápida.</p>

        <div class="mt-4">
            <a href="login.jsp" class="btn btn-danger btn-lg">Iniciar Sesión</a>
            <a href="registro.jsp" class="btn btn-outline-danger btn-lg">Registrarse</a>
        </div>
    </div>

    <%@include file="lib/footer.jsp" %>

</body>
</html>
