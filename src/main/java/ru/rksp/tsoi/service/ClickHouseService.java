package ru.rksp.tsoi.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.sql.*;
import java.time.LocalDateTime;

@Service
public class ClickHouseService {

    @Value("${clickhouse.url}")
    private String clickhouseUrl;

    public void saveEventCount(long count) {
        String sql = "INSERT INTO агрегаты_событий_парковки (дата_и_время_записи, количество_записей) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(clickhouseUrl);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            pstmt.setLong(2, count);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Ошибка при сохранении в ClickHouse", e);
        }
    }
}