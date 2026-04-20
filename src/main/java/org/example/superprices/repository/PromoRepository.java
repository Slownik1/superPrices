package org.example.superprices.repository;

import org.example.superprices.dto.PromoPOJO;
import org.example.superprices.entity.Promo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PromoRepository extends JpaRepository<Promo, Long> {

    @Query(value = "SELECT p.id, p.end_station, p.start_station, p.start_date, p.end_date, p.price, p.start_hour, p.end_hour FROM Promo p WHERE CAST(REPLACE(p.price, ' zł', '') AS DECIMAL) < 20 AND p.start_hour <10 OR (p.start_hour>15 AND p.start_hour <17) ORDER BY p.start_date",
            nativeQuery = true )
    List<PromoPOJO> findBestPromoForFuture();

}
