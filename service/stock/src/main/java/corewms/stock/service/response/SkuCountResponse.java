package corewms.stock.service.response;

import corewms.stock.entity.SkuCount;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@ToString
public class SkuCountResponse {

    private Long skuCountId;
    private Long skuId;
    private Long totalCount;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;

    public static SkuCountResponse from(SkuCount skuCount) {
        SkuCountResponse res = new SkuCountResponse();
        res.skuCountId = skuCount.getSkuCountId();
        res.skuId = skuCount.getSkuId();
        res.totalCount = skuCount.getTotalCount();
        res.version = skuCount.getVersion();
        res.createdAt = skuCount.getCreatedAt();
        res.modifiedAt = skuCount.getModifiedAt();
        return res;
    }
}
