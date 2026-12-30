package com.ampara.ampara_api.entity;

import com.ampara.ampara_api.enums.EstadoPoliza;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "polizas")
@Getter @Setter @NoArgsConstructor
public class Poliza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String numero;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin", nullable = false)
    private LocalDate fechaFin;

    @Column(name = "monto_asegurado", nullable = false, precision = 12, scale = 2)
    private BigDecimal montoAsegurado;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal prima;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoPoliza estado = EstadoPoliza.VIGENTE;
}