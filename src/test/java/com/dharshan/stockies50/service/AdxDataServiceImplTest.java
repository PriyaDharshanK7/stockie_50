package com.dharshan.stockies50.service;

import com.dharshan.stockies50.model.AdxData;
import org.junit.jupiter.api.Test;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AdxDataServiceImplTest {

    @Test
    void mapsLocalDateTimeAndTimestampRowValues() {
        LocalDateTime localDateTime = LocalDateTime.of(2026, 1, 2, 3, 4, 5);
        Timestamp sqlTimestamp = Timestamp.valueOf("2026-01-02 03:04:05");

        List<AdxData> result = AdxDataServiceImpl.mapRows(List.<Object[]>of(
                new Object[]{"TCS.NS", localDateTime, 30.5, 20.0, 10.0},
                new Object[]{"INFY.NS", sqlTimestamp, 28.0, 8.0, 22.0}
        ));

        assertEquals(2, result.size());
        assertEquals("TCS.NS", result.get(0).getSymbol());
        assertEquals(localDateTime, result.get(0).getTimestamp());
        assertEquals(30.5, result.get(0).getAdx());
        assertEquals(20.0, result.get(0).getPlusDi());
        assertEquals(10.0, result.get(0).getMinusDi());
        assertEquals("INFY.NS", result.get(1).getSymbol());
        assertEquals(localDateTime, result.get(1).getTimestamp());
    }
}
