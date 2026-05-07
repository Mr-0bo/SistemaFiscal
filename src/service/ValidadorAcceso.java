package service;

import model.*;
import audit.EventoAuditoria;
import audit.ProcesadorLogs;
import java.time.LocalDateTime;

public class ValidadorAcceso {
    private ProcesadorLogs auditor;

    public ValidadorAcceso(ProcesadorLogs auditor) {
        this.auditor = auditor;
    }

    public boolean validarSolicitud(Usuario usuario, Recurso recurso, Permiso accion) {
        if (!usuario.isActivo()) {
            registrar(usuario, recurso, accion, "RECHAZADO: Cuenta inactiva");
            return false;
        }

        boolean tienePermiso = false;
        for (Rol rol : usuario.getRoles()) {
            if (rol.getPermisos().contains(accion)) {
                tienePermiso = true;
                break;
            }
        }

        if (!tienePermiso) {
            registrar(usuario, recurso, accion, "RECHAZADO: Rol sin permisos");
            return false;
        }

        if (usuario.getUnidadAdministrativa() != Region.FEDERAL &&
                usuario.getUnidadAdministrativa() != recurso.getRegion()) {
            registrar(usuario, recurso, accion, "RECHAZADO: Jurisdicción regional distinta");
            return false;
        }

        if ((accion == Permiso.MODIFICAR || accion == Permiso.ELIMINAR) && recurso.isSensible()) {
            boolean supervisado = GestorSupervisor.solicitarAprobacion(usuario);
            if (!supervisado) {
                registrar(usuario, recurso, accion, "RECHAZADO: Sin aval de supervisor");
                return false;
            }
        }

        registrar(usuario, recurso, accion, "EXITOSO");
        return true;
    }

    private void registrar(Usuario u, Recurso r, Permiso p, String res) {
        EventoAuditoria evento = new EventoAuditoria(
                u.getId(),
                p.name(),
                r.getId(),
                LocalDateTime.now(),
                res
        );
        auditor.agregarEvento(evento);
    }
}