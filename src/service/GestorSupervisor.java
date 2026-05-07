package service;

import model.Usuario;

public class GestorSupervisor {
    public static boolean solicitarAprobacion(Usuario usuario) {
        return Math.random() > 0.2;
    }
}