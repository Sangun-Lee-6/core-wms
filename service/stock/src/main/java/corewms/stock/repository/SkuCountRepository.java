package corewms.stock.repository;

import corewms.stock.entity.SkuCount;
import corewms.stock.entity.Stock;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SkuCountRepository extends JpaRepository<SkuCount, Long> {

    @Lock(LockModeType.OPTIMISTIC)
    @Query("select sc.totalCount from SkuCount sc where sc.skuId = :skuId")
    Long findTotalCountBySkuId(@Param("skuId") Long skuId);
}
