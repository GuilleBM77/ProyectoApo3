/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.LinkedList;

public class GestionarUsuaiox {

    private static LinkedList<Usuario> listaUsuarios = new LinkedList<>();

    public void agregarUsuario(Usuario u) {
        listaUsuarios.add(u);
    }

    public void eliminarUsuario(String id) {
        listaUsuarios.removeIf(u -> u.getCedula().equals(id));
    }

    public LinkedList<Usuario> listarUsuarios() {
        return listaUsuarios;
    }

    public static LinkedList<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public boolean editarUsuario(Usuario usuarioEditado) {
        for (Usuario u : listaUsuarios) {
            if (u.getCedula().equals(usuarioEditado.getCedula())) {
                u.setNombre(usuarioEditado.getNombre());
                u.setEdad(usuarioEditado.getEdad());
                u.setCorreo(usuarioEditado.getCorreo());
                u.setDireccion(usuarioEditado.getDireccion());
                u.setTipoUsuario(usuarioEditado.getTipoUsuario());
                u.setPassword(usuarioEditado.getPassword());
                return true;
            }
        }
        return false;
        }
    }
