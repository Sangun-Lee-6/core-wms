package corewms.stock.service.response;

import corewms.stock.entity.Stock;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@ToString
public class StockResponse {

    private Long stockId;
    private Long skuId;
    private Long locationId;
    private Long onHand;
    private Long reserved;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;

    public static StockResponse from(Stock stock) {
        StockResponse res = new StockResponse();
        res.stockId = stock.getStockId();
        res.skuId = stock.getSkuId();
        res.locationId = stock.getLocationId();
        res.onHand = stock.getOnHand();
        res.reserved = stock.getReserved();
        res.createdAt = stock.getCreatedAt();
        res.modifiedAt = stock.getModifiedAt();
        return res;
    }
}
