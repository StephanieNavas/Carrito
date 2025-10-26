package com.carrito.carrito_api.view;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class VistaOrden {
    private Long idOrden;
    private String nombreUsuario;
    private LocalDateTime fecha;
    private Double total;

    public VistaOrden(Long idOrden, String nombreUsuario, LocalDateTime fecha, Double total){
        this.idOrden = idOrden;
        this.nombreUsuario = nombreUsuario;
        this.fecha = fecha;
        this.total = total;
    }
}
