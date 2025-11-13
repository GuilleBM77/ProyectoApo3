<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Food Xpress | Registro</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet"
          integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
          crossorigin="anonymous">

    <!-- Fuente y estilos -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/style.css">
</head>
<body class="login-body">

    <div class="login-container">
        <div class="login-card">
            <h1 class="text-center mb-3">🍕 Food Xpress</h1>
            <h3 class="text-center mb-4 text-danger">Registro de Usuario</h3>

            <form action="ServletregistroUsuario" method="post">
                <input type="hidden" name="accion" value="registrar">

                <div class="mb-3">
                    <label for="id" class="form-label">Identificación</label>
                    <input type="text" class="form-control" id="id" name="id" required>
                </div>

                <div class="mb-3">
                    <label for="nombre" class="form-label">Nombre completo</label>
                    <input type="text" class="form-control" id="nombre" name="nombre" required>
                </div>

                <div class="mb-3">
                    <label for="correo" class="form-label">Correo electrónico</label>
                    <input type="email" class="form-control" id="correo" name="correo" required>
                </div>

                <div class="mb-3">
                    <label for="contrasena" class="form-label">Contraseña</label>
                    <input type="password" class="form-control" id="contrasena" name="contrasena" required>
                </div>

                <button type="submit" class="btn btn-primary w-100 mb-3">Registrarse</button>
            </form>

            <p class="text-center">
                ¿Ya tienes cuenta? <a href="login.jsp" class="text-danger fw-bold">Inicia sesión</a>
            </p>
        </div>
    </div>

</body>
</html>
