package com.dharshan.stockies50.service;

import com.dharshan.stockies50.model.AdxData;
import com.dharshan.stockies50.repository.AdxDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AdxDataServiceImpl implements AdxDataService {

    @Autowired
    private AdxDataRepository adxDataRepository;

    @Override
    public List<AdxData> getTop5Bullish() {
        return mapRows(adxDataRepository.getTop5BullishStocksGrouped());
    }

    @Override
    public List<AdxData> getTop5Bearish() {
        return mapRows(adxDataRepository.getTop5BearishStocksGrouped());
    }

    static List<AdxData> mapRows(List<Object[]> rows) {
        List<AdxData> result = new ArrayList<>();
        for (Object[] row : rows) {
            AdxData data = new AdxData();
            data.setSymbol((String) row[0]);
            data.setTimestamp(toLocalDateTime(row[1]));
            data.setAdx(((Number) row[2]).doubleValue());
            data.setPlusDi(((Number) row[3]).doubleValue());
            data.setMinusDi(((Number) row[4]).doubleValue());
            result.add(data);
        }
        return result;
    }

    private static LocalDateTime toLocalDateTime(Object value) {
        if (value instanceof LocalDateTime localDateTime) {
            return localDateTime;
        }
        if (value instanceof Timestamp timestamp) {
            return timestamp.toLocalDateTime();
        }
        throw new IllegalArgumentException(
                "Unsupported ADX timestamp type: " + (value == null ? "null" : value.getClass().getName()));
    }
}
