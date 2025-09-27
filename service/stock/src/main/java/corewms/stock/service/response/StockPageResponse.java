package corewms.stock.service.response;

import lombok.Getter;
import lombok.ToString;

import java.util.List;

@Getter
@ToString
public class StockPageResponse {
    private List<StockResponse> stocks;
    private Long stockCount;

    public static StockPageResponse of(List<StockResponse> stocks, Long stockCount) {
        StockPageResponse response = new StockPageResponse();
        response.stocks = stocks;
        response.stockCount = stockCount;
        return response;
    }
}
