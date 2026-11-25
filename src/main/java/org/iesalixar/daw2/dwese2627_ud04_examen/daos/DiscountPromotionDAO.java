package org.iesalixar.daw2.dwese2627_ud04_examen.daos;

import org.iesalixar.daw2.dwese2627_ud04_examen.entities.DiscountCoupon;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.PromotionCampaign;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface DiscountPromotionDAO {
    List<DiscountCoupon> listAllDiscountCoupons();
    Page<DiscountCoupon> findAll(Pageable pageable);



    void insertDiscountCoupon(DiscountCoupon discountCoupon);
    void deleteDiscountCoupon(Long id);
}
