package corewms.stock.controller;


import corewms.stock.service.SkuCountService;
import corewms.stock.service.StockService;
import corewms.stock.service.request.StockCreateRequest;
import corewms.stock.service.response.StockPageResponse;
import corewms.stock.service.response.StockResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class StockController {
    private final StockService stockService;
    private final SkuCountService skuCountService;

    @GetMapping("/v1/stocks/{stockId}")
    public StockResponse read(@PathVariable Long stockId) {
        return stockService.read(stockId);
    }

    @GetMapping("/v1/stocks")
    public StockPageResponse readAll(
            @RequestParam("skuId") Long boardId,
            @RequestParam("page") Long page,
            @RequestParam("pageSize") Long pageSize
    ) {
        return stockService.readAll(boardId, page, pageSize);
    }

    @PostMapping("/v1/stocks")
    public StockResponse create(@RequestBody StockCreateRequest req) {
        return stockService.create(req);
    }

    @DeleteMapping("/v1/stocks/{stockId}")
    public void delete(@PathVariable Long stockId) {
        stockService.delete(stockId);
    }

    @GetMapping("/v1/stocks/count/{skuId}")
    public Long getCountBy(@PathVariable Long skuId) {
        return skuCountService.getCountOrZero(skuId);
    }

}
