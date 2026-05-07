package model;

import java.util.HashSet;
import java.util.Set;

public class Rol {
    private String nombre;
    private Set<Permiso> permisos;

    public Rol(String nombre) {
        this.nombre = nombre;
        this.permisos = new HashSet<>();
    }

    public void asignarPermiso(Permiso permiso) {
        this.permisos.add(permiso);
    }

    public String getNombre() { return nombre; }
    public Set<Permiso> getPermisos() { return permisos; }
}