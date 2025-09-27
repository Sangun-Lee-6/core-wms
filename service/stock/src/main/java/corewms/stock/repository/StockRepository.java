package corewms.stock.repository;

import corewms.stock.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StockRepository extends JpaRepository<Stock, Long> {

    @Query(value = """
            SELECT s.stock_id, s.sku_id, s.location_id, s.on_hand, s.reserved, s.created_at, s.modified_at
            FROM (
                SELECT stock_id
                FROM stock
                FORCE INDEX (idx_sku_stockid_desc)
                WHERE sku_id = :skuId
                ORDER BY stock_id DESC
                LIMIT :limit OFFSET :offset
                ) t
            LEFT JOIN stock s ON s.stock_id = t.stock_id
            """,
            nativeQuery = true)
    List<Stock> findAll(
            @Param("skuId") Long skuId,
            @Param("offset") Long offset,
            @Param("limit") Long limit
    );

    @Query(value = """
            SELECT count(*)
            FROM (
                SELECT stock_id
                FROM stock
                WHERE sku_id = :skuId
                LIMIT :limit
            ) t
            """,
            nativeQuery = true)
    Long count(
            @Param("skuId") Long skuId,
            @Param("limit") Long limit
    );
}
