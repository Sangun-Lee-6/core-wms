package corewms.stock.service.request;

import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@ToString
public class StockCreateRequest {
    private Long skuId;
    private Long locationId;
    private Long onHand;
}


