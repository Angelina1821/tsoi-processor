package ru.rksp.tsoi.repository;

import ru.rksp.tsoi.entity.ParkingEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ParkingEventRepository extends JpaRepository<ParkingEventEntity, Long> {

    @Query("SELECT COUNT(e) FROM ParkingEventEntity e")
    long countAllEvents();
}