package Modelo;

public class Usuario extends Persona {
    private String cedula;
    private String nombre;
    private int edad;
    private String correo;
    private String direccion;
    private String tipoUsuario;
    private String password;
    private String imagenPerfil;

    // Constructor vacío
    public Usuario() {
        super();
    }

    // Constructor completo
    public Usuario(String nombre, int edad, String cedula, String correo, String direccion,
                   String tipoUsuario, String password, String imagenPerfil) {
        super(nombre, edad, cedula, correo, password, imagenPerfil);
        this.cedula = cedula;
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
        this.direccion = direccion;
        this.tipoUsuario = tipoUsuario;
        this.password = password;
        this.imagenPerfil = imagenPerfil;
    }

    // ✅ Getters y Setters
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(String tipoUsuario) { this.tipoUsuario = tipoUsuario; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getImagenPerfil() { return imagenPerfil; }
    public void setImagenPerfil(String imagenPerfil) { this.imagenPerfil = imagenPerfil; }
}
