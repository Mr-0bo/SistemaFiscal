package audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProcesadorLogs {
    private List<EventoAuditoria> historial;

    public ProcesadorLogs() {
        this.historial = new ArrayList<>();
    }

    public void agregarEvento(EventoAuditoria evento) {
        this.historial.add(evento);
    }

    public ReporteActividad generarReporte() {
        long exitos = historial.stream().filter(e -> e.getResultado().equals("EXITOSO")).count();
        long fallos = historial.size() - exitos;

        Map<String, Long> porUsuario = historial.stream()
                .collect(Collectors.groupingBy(EventoAuditoria::getUsuarioId, Collectors.counting()));

        return new ReporteActividad(historial.size(), exitos, fallos, porUsuario);
    }
}