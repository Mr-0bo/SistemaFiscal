package model;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String id;
    private String nombre;
    private List<Rol> roles;
    private Region unidadAdministrativa;
    private boolean activo;

    public Usuario(String id, String nombre, Region unidad) {
        this.id = id;
        this.nombre = nombre;
        this.unidadAdministrativa = unidad;
        this.roles = new ArrayList<>();
        this.activo = true;
    }

    public void agregarRol(Rol rol) {
        this.roles.add(rol);
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public List<Rol> getRoles() { return roles; }
    public Region getUnidadAdministrativa() { return unidadAdministrativa; }
    public boolean isActivo() { return activo; }
}