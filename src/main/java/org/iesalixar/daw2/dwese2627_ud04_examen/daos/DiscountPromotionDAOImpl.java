package org.iesalixar.daw2.dwese2627_ud04_examen.daos;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.DiscountCoupon;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
@Transactional
public class DiscountPromotionDAOImpl implements DiscountPromotionDAO {

    private static final Logger logger = LoggerFactory.getLogger(RegionDAOImpl.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<DiscountCoupon> listAllPromotionCampaign() {
        return List.of();
    }

    @Override
    public void insertDiscountCoupon(DiscountCoupon discountCoupon) {

    }

    @Override
    public void deleteDiscountCoupon(Long id) {

    }
}
