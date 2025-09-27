package corewms.stock.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Table(name = "stock")
@Entity
@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Stock {
    @Id
    private Long stockId;
    private Long skuId;
    private Long locationId;
    private Long onHand;
    private Long reserved; // 주문은 들어왔지만 피킹 전
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;

    //==팩토리 메서드==//
    public static Stock create(Long stockId, Long skuId, Long locationId, Long onHand) {
        Stock stock = new Stock();
        stock.stockId = stockId;
        stock.skuId = skuId;
        stock.locationId = locationId;
        stock.onHand = onHand;
        stock.reserved = 0L;
        stock.createdAt = LocalDateTime.now();
        stock.modifiedAt = stock.createdAt;
        return stock;
    }

    //==비즈니스 메서드==//

    /**
     * 재고 예약(주문이 들어왔지만 피킹하기 전 상태)
     */
    public void reserve(Long quantity) {
        if (onHand - reserved < quantity) {
            throw new IllegalArgumentException("가용재고 부족");
        }

        reserved += quantity;
        modifiedAt = LocalDateTime.now();
    }

    /**
     * 피킹
     * - 예약된 수량 중 피킹된 수량만큼 재고 감소
     */
    public void pick(Long quantity) {
        if(quantity < 0) throw new IllegalArgumentException("피킹 수량은 0보다 커야함");
        if (reserved < quantity) {
            throw new IllegalStateException(
                    String.format("피킹 불가: 요청 수량(%d)이 예약된 수량(%d) 초과", quantity, reserved)
            );
        }

        reserved -= quantity;
        onHand -= quantity;
        modifiedAt = LocalDateTime.now();
    }
}
