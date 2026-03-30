package org.example.superprices.Repository;

import org.example.superprices.Entity.Promo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromoRepository extends JpaRepository<Promo, Long> {
}
