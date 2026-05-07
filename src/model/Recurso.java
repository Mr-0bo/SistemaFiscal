package model;

public class Recurso {
    private String id;
    private String descripcion;
    private Region region;
    private boolean sensible;

    public Recurso(String id, String descripcion, Region region, boolean sensible) {
        this.id = id;
        this.descripcion = descripcion;
        this.region = region;
        this.sensible = sensible;
    }

    public String getId() { return id; }
    public Region getRegion() { return region; }
    public boolean isSensible() { return sensible; }
}