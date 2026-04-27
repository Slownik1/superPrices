package org.example.superprices.service;

import org.example.superprices.dto.PromoPOJO;
import org.example.superprices.entity.Promo;
import org.example.superprices.repository.PromoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PromoService {

    private final PromoRepository promoRepository;

    public PromoService(PromoRepository promoRepository) {
        this.promoRepository = promoRepository;
    }

    @Transactional
    public void save(Promo promo){
        System.out.println(promo.toString());
        promoRepository.save(promo);
    }

    public List<PromoPOJO> bestPromos(){
        return promoRepository.findBestPromoForFuture();
    }
}
