package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HistorialAtencion {
    private final LocalDateTime fechaHora;
    private final String tipo;
    private final Cliente cliente;

    public HistorialAtencion(String tipo, Cliente cliente) {
        this.fechaHora = LocalDateTime.now();
        this.tipo = tipo;
        this.cliente = cliente;
    }

    public Object[] toObjectArray() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return new Object[]{
                fechaHora.format(formatter),
                tipo,
                cliente.toString()
        };
    }
}