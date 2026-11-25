package org.iesalixar.daw2.dwese2627_ud04_examen.mappers;

import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.DiscountCouponDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.ProvinceCreateDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.ProvinceDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.DiscountCoupon;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.PromotionCampaign;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.Province;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.Region;

import java.util.List;

public class DiscountCouponMapper {

    public static DiscountCouponDTO toDTO(DiscountCoupon entity){
        if (entity == null) return null;

        DiscountCouponDTO dto = new DiscountCouponDTO();
        dto.setId(entity.getId());
        dto.setCode(entity.getCode());
        dto.setDescription(entity.getDescription());
        dto.setDiscount_percentage(entity.getDiscount_percentage());
        dto.setValid_until(entity.getValid_until());
        dto.setActive(entity.getActive());
        dto.setCampaignId(entity.getPromotionCampaign().getId());
        return dto;
    }

    public static List<DiscountCouponDTO> toDTOList(List<DiscountCoupon> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(DiscountCouponMapper::toDTO).toList();
    }

    public static DiscountCoupon toEntity(DiscountCouponDTO dto) {
        if (dto == null) return null;
        DiscountCoupon d = new DiscountCoupon();
        d.setId(dto.getId());
        d.setCode(dto.getCode());
        d.setDescription(dto.getDescription());
        d.setActive(dto.getActive());
        d.setImage_path(dto.getImage_path());
        d.setDiscount_percentage(dto.getDiscount_percentage());

        PromotionCampaign promotionCampaign = new PromotionCampaign();
        promotionCampaign.setId(dto.getCampaignId());
        d.setPromotionCampaign(promotionCampaign);
        return d;
    }

}
