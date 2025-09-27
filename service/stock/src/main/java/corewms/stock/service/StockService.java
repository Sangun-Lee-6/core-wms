package corewms.stock.service;

import corewms.stock.entity.Stock;
import corewms.stock.infrastructure.SnowflakeIdGenerator;
import corewms.stock.repository.StockRepository;
import corewms.stock.service.request.StockCreateRequest;
import corewms.stock.service.response.StockResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StockService {
    private final SnowflakeIdGenerator snowflake = new SnowflakeIdGenerator();
    private final StockRepository stockRepository;

    @Transactional
    public StockResponse create(StockCreateRequest req) {
        Stock stock = stockRepository.save(
                Stock.create(snowflake.nextId(), req.getSkuId(), req.getLocationId(), req.getOnHand())
        );
        return StockResponse.from(stock);
    }

    public StockResponse read(Long stockId) {
        return StockResponse.from(stockRepository.findById(stockId).orElseThrow());
    }

    @Transactional
    public void delete(Long stockId) {
        stockRepository.deleteById(stockId);
    }


}
