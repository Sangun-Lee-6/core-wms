package corewms.stock.service;

import corewms.stock.entity.Stock;
import corewms.stock.infrastructure.SnowflakeIdGenerator;
import corewms.stock.repository.StockRepository;
import corewms.stock.service.request.StockCreateRequest;
import corewms.stock.service.response.StockPageResponse;
import corewms.stock.service.response.StockResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StockService {
    private final SnowflakeIdGenerator snowflake = new SnowflakeIdGenerator();
    private final StockRepository stockRepository;
    private final SkuCountService skuCountService;

    @Transactional
    public StockResponse create(StockCreateRequest req) {
        Stock stock = stockRepository.save(
                Stock.create(snowflake.nextId(), req.getSkuId(), req.getLocationId(), req.getOnHand())
        );

        skuCountService.applyDelta(req.getSkuId(), req.getOnHand()); // 합계 증가
        return StockResponse.from(stock);
    }

    public StockResponse read(Long stockId) {
        return StockResponse.from(stockRepository.findById(stockId).orElseThrow());
    }

    @Transactional
    public void delete(Long stockId) {
        Stock stock = stockRepository.findById(stockId).orElseThrow();
        long delta = -stock.getOnHand();
        stockRepository.deleteById(stockId);
        skuCountService.applyDelta(stock.getSkuId(), delta); // 합계 차감
    }

    public StockPageResponse readAll(Long skuId, Long page, Long pageSize) {
        return StockPageResponse.of(
                stockRepository.findAll(skuId, (page - 1) * pageSize, pageSize).stream()
                        .map(StockResponse::from)
                        .toList(),
                stockRepository.count(
                        skuId,
                        PageLimitCalculator.calculatePageLimit(page, pageSize, 10L) // 정책: 이동가능한 페이지 10개
                )
        );
    }
}
