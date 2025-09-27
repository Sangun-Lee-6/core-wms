package data;

import corewms.stock.StockApplication;
import corewms.stock.entity.Stock;
import corewms.stock.infrastructure.SnowflakeIdGenerator;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;

@SpringBootTest(classes = StockApplication.class)
public class DataInitializer {

    @PersistenceContext
    EntityManager em;
    @Autowired
    TransactionTemplate transactionTemplate;
    SnowflakeIdGenerator snowflake = new SnowflakeIdGenerator();
    CountDownLatch latch = new CountDownLatch(EXECUTE_COUNT);

    static final int BULK_INSERT_SIZE = 2000;
    static final int EXECUTE_COUNT = 6000; // 2000 * 6000 = 12,000,000

    @Test
    void initialize() throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        for (int i = 0; i < EXECUTE_COUNT; i++) {
            final long start = (long) i * BULK_INSERT_SIZE;
            final long end = start + BULK_INSERT_SIZE;
            executorService.submit(() -> {
                insert(start, end);
                latch.countDown();
            });
        }
        latch.await();
        executorService.shutdown();
    }

    void insert(long startIndex, long endIndex) {
        transactionTemplate.executeWithoutResult(tx -> {
            int totalSku = 10000;

            for (long idx = startIndex; idx < endIndex; idx++) {
                long skuId = (idx % totalSku) + 1;
                long locationId = (idx / totalSku) + 1;
                long onHand = ThreadLocalRandom.current().nextInt(0, 501);

                Stock stock = Stock.create(
                        snowflake.nextId(),
                        skuId,
                        locationId,
                        onHand
                );
                em.persist(stock);
            }
        });
    }

}
