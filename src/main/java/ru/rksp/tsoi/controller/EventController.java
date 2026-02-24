package ru.rksp.tsoi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ru.rksp.tsoi.repository.ParkingEventRepository;
import ru.rksp.tsoi.service.ClickHouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/events")
@Tag(name = "События парковки", description = "API для работы с событиями парковки")
public class EventController {

    @Autowired
    private ParkingEventRepository eventRepository;

    @Autowired
    private ClickHouseService clickHouseService;

    @PostMapping("/count")
    @Operation(summary = "Получить количество записей и сохранить в ClickHouse")
    public Map<String, Object> getEventCount() {
        long count = eventRepository.countAllEvents();

        // Сохраняем в ClickHouse
        clickHouseService.saveEventCount(count);

        Map<String, Object> response = new HashMap<>();
        response.put("count", count);
        response.put("timestamp", java.time.LocalDateTime.now().toString());
        response.put("message", "Данные сохранены в ClickHouse");

        return response;
    }
}