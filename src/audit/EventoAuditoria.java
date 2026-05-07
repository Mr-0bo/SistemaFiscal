package audit;

import java.time.LocalDateTime;

public class EventoAuditoria {
    private String usuarioId;
    private String operacion;
    private String recursoId;
    private LocalDateTime timestamp;
    private String resultado;

    public EventoAuditoria(String usuarioId, String operacion, String recursoId, LocalDateTime timestamp, String resultado) {
        this.usuarioId = usuarioId;
        this.operacion = operacion;
        this.recursoId = recursoId;
        this.timestamp = timestamp;
        this.resultado = resultado;
    }

    public String getUsuarioId() { return usuarioId; }
    public String getResultado() { return resultado; }
    public String getOperacion() { return operacion; }
}