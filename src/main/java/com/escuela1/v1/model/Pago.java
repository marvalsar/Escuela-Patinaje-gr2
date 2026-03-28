package com.escuela1.v1.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pagos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "alumno_id", nullable = false)
    private Usuario alumno;

    @Column(nullable = false, length = 50)
    private String metodoPago; // Ej: Transferencia, Efectivo, Tarjeta

    @Column(nullable = false)
    private BigDecimal monto;

    @Column(nullable = false, length = 20)
    private String estado; // Ej: PENDIENTE, PAGADO

    @Column(nullable = false)
    private LocalDateTime fechaRegistro;
}
