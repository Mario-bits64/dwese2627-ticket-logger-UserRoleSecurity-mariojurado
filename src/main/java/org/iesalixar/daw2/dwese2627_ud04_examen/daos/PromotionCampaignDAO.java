package org.iesalixar.daw2.dwese2627_ud04_examen.daos;

import org.iesalixar.daw2.dwese2627_ud04_examen.entities.PromotionCampaign;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.Province;

import java.util.List;

public interface PromotionCampaignDAO {
    List<PromotionCampaign> listAllPromotionCampaign();
    //mira la paginacion

    void insertPromotionCampaign(PromotionCampaign promotionCampaign);
    void deletePromotionCampaign(Long id);
}
