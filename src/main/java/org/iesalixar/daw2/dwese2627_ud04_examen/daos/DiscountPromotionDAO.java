package org.iesalixar.daw2.dwese2627_ud04_examen.daos;

import org.iesalixar.daw2.dwese2627_ud04_examen.entities.DiscountCoupon;

import java.util.List;

public interface DiscountPromotionDAO {
    List<DiscountCoupon> listAllPromotionCampaign();
    //mira la paginacion

    void insertDiscountCoupon(DiscountCoupon discountCoupon);
    void deleteDiscountCoupon(Long id);
}
