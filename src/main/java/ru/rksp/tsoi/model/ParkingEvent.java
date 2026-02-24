package ru.rksp.tsoi.model;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ParkingEvent {
    private Long идентификатор;
    private String госномер;
    private String номер_парковки;
    private BigDecimal стоимость;
    private String способ_оплаты;
    private LocalDateTime дата_события;
}