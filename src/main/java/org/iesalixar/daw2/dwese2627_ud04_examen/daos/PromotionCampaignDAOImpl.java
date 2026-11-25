package org.iesalixar.daw2.dwese2627_ud04_examen.daos;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.PromotionCampaign;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.Region;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class PromotionCampaignDAOImpl implements PromotionCampaignDAO {

    private static final Logger logger = LoggerFactory.getLogger(RegionDAOImpl.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<PromotionCampaign> listAllPromotionCampaign() {
        logger.info("Listing all regions from the database.");
        String hql = "SELECT p FROM PromotionCampaign p";
        List<Region> regions = entityManager.createQuery(hql, Region.class).getResultList();
        logger.info("Retrieved {} regions from the database.", regions.size());
        return regions;
        return List.of();
    }

    @Override
    public void insertPromotionCampaign(PromotionCampaign promotionCampaign) {

    }

    @Override
    public void deletePromotionCampaign(Long id) {

    }
}
