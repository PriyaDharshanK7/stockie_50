package com.dharshan.stockies50.util;

import com.dharshan.stockies50.util.Nifty50DataADX.AdxResult;
import com.dharshan.stockies50.util.Nifty50DataADX.StockData;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Nifty50DataADXTest {

    private static List<StockData> steadyUptrend(int count) {
        List<StockData> data = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            double close = 100 + i;
            data.add(new StockData(1_700_000_000L + i * 3600L, close + 1, close - 1, close));
        }
        return data;
    }

    @Test
    void firstAdxUsesAllDirectionalIndexValues() {
        int period = 3;
        AdxResult result = Nifty50DataADX.calculateAdx("UP", steadyUptrend(10), period);

        // In a steady uptrend +DM is always 1 and -DM is always 0, so DX is 100.
        // The first ADX is the average of DX[period..2*period-1], so it must be 100.
        int firstAdxIndex = period * 2 - 1;
        for (int i = firstAdxIndex; i < result.adx.length; i++) {
            assertEquals(100.0, result.adx[i], 0.0001, "ADX at index " + i);
        }
        assertEquals(50.0, result.plusDI[period], 0.0001);
        assertEquals(0.0, result.minusDI[period], 0.0001);
    }

    @Test
    void shortSeriesDoesNotThrow() {
        int period = 3;
        AdxResult result = Nifty50DataADX.calculateAdx("SHORT", steadyUptrend(period + 2), period);

        assertEquals(period + 2, result.adx.length);
        for (double value : result.adx) {
            assertEquals(0.0, value, 0.0001);
        }
    }

    @Test
    void flatSeriesProducesFiniteValues() {
        List<StockData> data = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            data.add(new StockData(1_700_000_000L + i * 3600L, 100, 100, 100));
        }

        AdxResult result = Nifty50DataADX.calculateAdx("FLAT", data, 3);

        for (int i = 0; i < result.adx.length; i++) {
            assertTrue(Double.isFinite(result.plusDI[i]), "+DI is not finite at index " + i);
            assertTrue(Double.isFinite(result.minusDI[i]), "-DI is not finite at index " + i);
            assertTrue(Double.isFinite(result.adx[i]), "ADX is not finite at index " + i);
        }
    }
}
