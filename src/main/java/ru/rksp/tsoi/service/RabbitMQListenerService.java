package ru.rksp.tsoi.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import ru.rksp.tsoi.entity.ParkingEventEntity;
import ru.rksp.tsoi.model.ParkingEvent;
import ru.rksp.tsoi.repository.ParkingEventRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQListenerService {

    @Autowired
    private ParkingEventRepository eventRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @RabbitListener(queues = "events.raw")
    public void receiveMessage(String message) {
        try {
            ParkingEvent event = objectMapper.readValue(message, ParkingEvent.class);

            ParkingEventEntity entity = new ParkingEventEntity();
            entity.setГосномер(event.getГосномер());
            entity.setНомер_парковки(event.getНомер_парковки());
            entity.setСтоимость(event.getСтоимость());
            entity.setСпособ_оплаты(event.getСпособ_оплаты());
            entity.setДата_события(event.getДата_события());

            eventRepository.save(entity);
            System.out.println("Сохранено событие: " + entity.getИдентификатор());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}