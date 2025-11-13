package Modelo;

import java.io.*;
import java.util.ArrayList;

public class GestionarUsuarios {

    private final String rutaArchivo;
    private ArrayList<Usuario> usuarios;

    public GestionarUsuarios(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        this.usuarios = leerArchivo();
    }

    // 🔹 Agregar usuario al archivo y a la lista
    public boolean agregarUsuario(Usuario usuario) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo, true))) {
            // Usamos COMAS para mantener coherencia con leerArchivo()
            bw.write(String.join(",",
                    usuario.getCedula(),
                    usuario.getNombre(),
                    String.valueOf(usuario.getEdad()),
                    usuario.getCorreo(),
                    usuario.getDireccion(),
                    usuario.getTipoUsuario(),
                    usuario.getPassword(),
                    usuario.getImagenPerfil() != null ? usuario.getImagenPerfil() : ""
            ));
            bw.newLine();
            usuarios.add(usuario); // Agregar también a la lista en memoria
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🔹 Retornar todos los usuarios
    public ArrayList<Usuario> getUsuarios() {
        return new ArrayList<>(usuarios);
    }

    // 🔹 Buscar usuario por correo y contraseña
    public Usuario buscarPorCorreoYPassword(String correo, String password) {
        for (Usuario u : usuarios) {
            if (u.getCorreo().equalsIgnoreCase(correo) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    // 🔹 Guardar toda la lista al archivo
    private void guardarArchivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo, false))) {
            for (Usuario u : usuarios) {
                bw.write(String.join(",",
                        u.getCedula(),
                        u.getNombre(),
                        String.valueOf(u.getEdad()),
                        u.getCorreo(),
                        u.getDireccion(),
                        u.getTipoUsuario(),
                        u.getPassword(),
                        u.getImagenPerfil() != null ? u.getImagenPerfil() : ""
                ));
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 🔹 Leer el archivo al iniciar
    private ArrayList<Usuario> leerArchivo() {
        ArrayList<Usuario> lista = new ArrayList<>();
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] c = linea.split(",");
                if (c.length >= 7) {
                    Usuario u = new Usuario();
                    u.setCedula(c[0]);
                    u.setNombre(c[1]);
                    u.setEdad(Integer.parseInt(c[2]));
                    u.setCorreo(c[3]);
                    u.setDireccion(c[4]);
                    u.setTipoUsuario(c[5]);
                    u.setPassword(c[6]);
                    if (c.length >= 8) u.setImagenPerfil(c[7]);
                    lista.add(u);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
