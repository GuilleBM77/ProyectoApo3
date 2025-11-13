<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Food Xpress | Iniciar Sesión</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet"
          integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
          crossorigin="anonymous">

    <!-- Fuente y estilos -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/style.css">
</head>

<body class="bg-light d-flex align-items-center justify-content-center vh-100">

    <div class="card shadow-lg p-4" style="max-width: 400px; width: 100%;">
        <h1 class="text-center text-danger mb-3">🍔 Food Xpress</h1>
        <h4 class="text-center mb-4">Iniciar Sesión</h4>

        <!-- 🔹 FORMULARIO DE LOGIN -->
      <form action="ServletLogin" method="post">
    <input type="hidden" name="accion" value="login">

    <div class="mb-3">
        <label for="correo" class="form-label">Correo electrónico</label>
        <input type="email" class="form-control" id="correo" name="correo" required>
    </div>

    <div class="mb-3">
        <label for="contrasena" class="form-label">Contraseña</label>
        <input type="password" class="form-control" id="contrasena" name="contrasena" required>
    </div>

            <button type="submit" class="btn btn-danger w-100 mb-3">Acceder</button>
        </form>

        <p class="text-center mb-0">
            ¿No tienes cuenta?
            <a href="registro.jsp" class="text-danger fw-bold text-decoration-none">Regístrate aquí</a>
        </p>
    </div>

</body>
</html>
