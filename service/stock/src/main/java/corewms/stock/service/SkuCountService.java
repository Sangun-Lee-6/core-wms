package corewms.stock.service;

import corewms.stock.entity.SkuCount;
import corewms.stock.repository.SkuCountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SkuCountService {

    private final SkuCountRepository skuCountRepository;

    /**
     * skuId에 해당하는 totalCount 조회
     */
    public Long getCountOrZero(Long skuId) {
        if (skuId == null) throw new IllegalArgumentException();

        Long totalCount = skuCountRepository.findTotalCountBySkuId(skuId);
        if(totalCount == null) totalCount = 0L;

        return totalCount;
    }

    @Transactional
    @Retryable(
            retryFor = { OptimisticLockingFailureException.class },
            maxAttempts = 5,
            backoff = @Backoff(delay = 20, multiplier = 2, random = true)
    )
    public void applyDelta(Long skuId, long delta) {
        if (delta == 0) return;
        SkuCount skuCount = skuCountRepository.findBySkuId(skuId)
                .orElseThrow(() -> new IllegalArgumentException("sku 없음: " + skuId));
        skuCount.applyDelta(delta);
    }
}
