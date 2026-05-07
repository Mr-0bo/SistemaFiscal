package audit;

import java.util.Map;

public class ReporteActividad {
    private int totalEventos;
    private long exitos;
    private long fallos;
    private Map<String, Long> consultasPorUsuario;

    public ReporteActividad(int total, long exitos, long fallos, Map<String, Long> porUsuario) {
        this.totalEventos = total;
        this.exitos = exitos;
        this.fallos = fallos;
        this.consultasPorUsuario = porUsuario;
    }

    public void imprimir() {
        System.out.println("---------- REPORTE ESTRUCTURADO DE AUDITORIA ----------");
        System.out.println("Total de eventos procesados: " + totalEventos);
        System.out.println("Accesos Exitosos: " + exitos);
        System.out.println("Accesos Denegados: " + fallos);
        System.out.println("Actividad por ID de Usuario:");
        consultasPorUsuario.forEach((id, cant) -> System.out.println(" > Usuario " + id + ": " + cant + " acciones"));
        System.out.println("-------------------------------------------------------");
    }
}