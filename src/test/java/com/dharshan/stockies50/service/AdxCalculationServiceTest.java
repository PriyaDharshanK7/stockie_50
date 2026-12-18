package com.dharshan.stockies50.service;

import com.dharshan.stockies50.repository.AdxDataRepository;
import com.dharshan.stockies50.util.Nifty50DataADX;
import com.dharshan.stockies50.util.Nifty50DataADX.StockData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class AdxCalculationServiceTest {

    @Mock
    private AdxDataRepository adxDataRepository;

    @InjectMocks
    private AdxCalculationService adxCalculationService;

    @Test
    void skipsSymbolWithFewerThanTwoPeriodsOfCandles() {
        List<StockData> shortSeries = new ArrayList<>();
        for (int i = 0; i < 27; i++) {
            shortSeries.add(new StockData(i, 100, 100, 100));
        }

        try (MockedStatic<Nifty50DataADX> adxData = mockStatic(Nifty50DataADX.class)) {
            adxData.when(() -> Nifty50DataADX.fetchStockData(anyString()))
                    .thenReturn(shortSeries);
            adxCalculationService.calculateAndStoreAdx();
        }

        verifyNoInteractions(adxDataRepository);
    }
}
