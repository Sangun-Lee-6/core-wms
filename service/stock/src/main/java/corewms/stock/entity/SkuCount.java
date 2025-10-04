package corewms.stock.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Table(name = "sku_count")
@Entity
@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SkuCount {
    @Id
    private Long skuCountId;
    @Column(unique = true)
    private Long skuId;
    private Long totalCount;
    @Version
    private Long version;

    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;

    //==팩토리 메서드==//
    public static SkuCount create(Long skuCountId, Long skuId) {
        SkuCount skuCount = new SkuCount();
        skuCount.skuCountId = skuCountId;
        skuCount.skuId = skuId;
        skuCount.totalCount = 0L;
        skuCount.version = 0L;
        skuCount.createdAt = LocalDateTime.now();
        skuCount.modifiedAt = skuCount.createdAt;
        return skuCount;
    }

    //==비즈니스 메서드==//
    /** 수량 변화 */
    public void applyDelta(long delta) {
        if (delta == 0) return;
        long next;
        try {
            next = calculateNextCount(delta);
        } catch (ArithmeticException overflow) {
            throw new IllegalStateException("재고 합계 오버플로 발생", overflow);
        }
        if (next < 0) {
            throw new IllegalStateException("재고 수량이 부족. 현재=" + this.totalCount + ", delta=" + delta);
        }
        this.totalCount = next;
        this.modifiedAt = LocalDateTime.now();
    }

    /**
     * 현재 totalCount에 delta를 더하거나 빼서 새 값을 계산
     */
    private long calculateNextCount(long delta) {
        return Math.addExact(this.totalCount, delta);
    }
}
