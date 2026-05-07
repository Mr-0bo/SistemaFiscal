import model.*;
import service.ValidadorAcceso;
import audit.ProcesadorLogs;

public class Main {
    public static void main(String[] args) {
        ProcesadorLogs moduloAuditoria = new ProcesadorLogs();
        ValidadorAcceso motorValidacion = new ValidadorAcceso(moduloAuditoria);

        Rol auditorRol = new Rol("Auditor");
        auditorRol.asignarPermiso(Permiso.CONSULTAR);
        auditorRol.asignarPermiso(Permiso.AUDITAR);

        Rol adminRol = new Rol("Administrador");
        adminRol.asignarPermiso(Permiso.CONSULTAR);
        adminRol.asignarPermiso(Permiso.MODIFICAR);

        Usuario mario = new Usuario("M-001", "Mario Obo", Region.NORTE);
        mario.agregarRol(auditorRol);
        mario.agregarRol(adminRol);

        Recurso declaracionNorte = new Recurso("REC-101", "Declaracion Anual", Region.NORTE, false);
        Recurso baseDatosSur = new Recurso("REC-999", "Base Critica Sur", Region.SUR, true);

        System.out.println("Ejecutando simulacion de accesos...");

        motorValidacion.validarSolicitud(mario, declaracionNorte, Permiso.CONSULTAR);
        motorValidacion.validarSolicitud(mario, baseDatosSur, Permiso.CONSULTAR);
        motorValidacion.validarSolicitud(mario, declaracionNorte, Permiso.MODIFICAR);
        motorValidacion.validarSolicitud(mario, declaracionNorte, Permiso.ELIMINAR);

        moduloAuditoria.generarReporte().imprimir();
    }
}