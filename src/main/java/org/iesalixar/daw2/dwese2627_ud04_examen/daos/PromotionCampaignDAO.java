package org.iesalixar.daw2.dwese2627_ud04_examen.daos;

import org.iesalixar.daw2.dwese2627_ud04_examen.entities.PromotionCampaign;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PromotionCampaignDAO {
    List<PromotionCampaign> listAllPromotionCampaign();
    //mira la paginacion

    Page<PromotionCampaign> findAll(Pageable pageable);

    void insertPromotionCampaign(PromotionCampaign promotionCampaign);
    void deletePromotionCampaign(Long id);
}
