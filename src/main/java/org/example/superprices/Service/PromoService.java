package org.example.superprices.Service;

import org.example.superprices.DTO.PromoPOJO;
import org.example.superprices.Entity.Promo;
import org.example.superprices.Repository.PromoRepository;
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
    public Promo save(Promo promo){
        return promoRepository.save(promo);
    }

    public void bestPromos(){
        List<PromoPOJO> promoList = promoRepository.findBestPromoForFuture();
        promoList.stream().forEach(System.out::println);
    }
}
