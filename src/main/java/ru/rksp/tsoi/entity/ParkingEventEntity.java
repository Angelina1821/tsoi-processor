package ru.rksp.tsoi.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "сырые_события_парковки")
@Data
public class ParkingEventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long идентификатор;

    @Column(name = "госномер", nullable = false)
    private String госномер;

    @Column(name = "номер_парковки", nullable = false)
    private String номер_парковки;

    @Column(name = "стоимость", nullable = false)
    private BigDecimal стоимость;

    @Column(name = "способ_оплаты", nullable = false)
    private String способ_оплаты;

    @Column(name = "дата_события", nullable = false)
    private LocalDateTime дата_события;
}