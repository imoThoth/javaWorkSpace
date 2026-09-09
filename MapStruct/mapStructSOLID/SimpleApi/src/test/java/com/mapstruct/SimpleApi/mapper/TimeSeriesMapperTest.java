package com.mapstruct.SimpleApi.mapper;

import com.mapstruct.SimpleApi.finazon.mapper.TimeSeriesMapper;
import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.MetaData;
import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.OHLC;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class TimeSeriesMapperTest {

    private final TimeSeriesMapper mapper = Mappers.getMapper(TimeSeriesMapper.class);

    @Test
    public void testToApiResponse() {

        Map<String, Object> map = getMockObjectMap();
        ApiResponse apiResponse = mapper.toApiResponse(map);
        MetaData metaData = apiResponse.getMetaData();
        Map<String, OHLC> dailyTimeSeries = apiResponse.getDailyTimeSeries();
        OHLC ohlc = dailyTimeSeries.get("2024-07-31");

        assertNotNull(apiResponse);
        assertNotNull(apiResponse.getMetaData());
        assertNotNull(apiResponse.getDailyTimeSeries());
        assertEquals("Daily Prices (open, high, low, close) and Volumes", metaData.getInformation());
        assertEquals("IBM", metaData.getSymbol());
        assertEquals("2024-07-31", metaData.getLastRefreshed());
        assertEquals("Compact", metaData.getOutputSize());
        assertEquals("US/Eastern", metaData.getTimeZone());
        assertNotNull(dailyTimeSeries);
        assertNotNull(ohlc);
        assertEquals("145.67", ohlc.getOpen());
        assertEquals("147.34", ohlc.getHigh());
        assertEquals("144.90", ohlc.getLow());
        assertEquals("146.28", ohlc.getClose());
        assertEquals("1234567", ohlc.getVolume());
    }

    private static Map<String, Object> getMockObjectMap() {
        Map<String, Object> map = new HashMap<>();
        Map<String, Object> metaDataMap = new HashMap<>();
        metaDataMap.put("1. Information", "Daily Prices (open, high, low, close) and Volumes");
        metaDataMap.put("2. Symbol", "IBM");
        metaDataMap.put("3. Last Refreshed", "2024-07-31");
        metaDataMap.put("4. Output Size", "Compact");
        metaDataMap.put("5. Time Zone", "US/Eastern");
        map.put("Meta Data", metaDataMap);

        Map<String, Object> dailyTimeSeriesMap = new HashMap<>();
        Map<String, Object> ohlcMap = new HashMap<>();
        ohlcMap.put("1. open", "145.67");
        ohlcMap.put("2. high", "147.34");
        ohlcMap.put("3. low", "144.90");
        ohlcMap.put("4. close", "146.28");
        ohlcMap.put("5. volume", "1234567");
        dailyTimeSeriesMap.put("2024-07-31", ohlcMap);
        map.put("Time Series (Daily)", dailyTimeSeriesMap);

        return map;
    }

}
