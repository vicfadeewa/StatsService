package ru.netology.stats;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StatsServiceTest {
    long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test //1
    void sumSales() {
        StatsService service = new StatsService();
        assertEquals(180, service.sumSales(sales));
    }

    @Test //2
    void averageSales() {
        StatsService service = new StatsService();
        assertEquals(15.0, service.averageSales(sales));
    }

    @Test //3
    void maxSalesMonth() {
        StatsService service = new StatsService();
        assertEquals(8, service.maxSalesMonth(sales));
    }

    @Test //4
    void minSales() {
        StatsService service = new StatsService();
        assertEquals(9, service.minSales(sales));
    }

    @Test //5
    void belowAverage() {
        StatsService service = new StatsService();
        assertEquals(5, service.belowAverage(sales));
    }

    @Test //6
    void aboveAverage() {
        StatsService service = new StatsService();
        assertEquals(5, service.aboveAverage(sales));
    }
}
