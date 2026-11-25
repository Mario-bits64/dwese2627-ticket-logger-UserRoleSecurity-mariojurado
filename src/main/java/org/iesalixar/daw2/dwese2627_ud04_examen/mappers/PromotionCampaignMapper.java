package org.iesalixar.daw2.dwese2627_ud04_examen.mappers;

import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.DiscountCouponDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.PromotionCampaignDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.ProvinceDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.RegionCreateDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.DiscountCoupon;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.PromotionCampaign;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.Province;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.Region;

import java.util.List;

public class PromotionCampaignMapper {
    public static PromotionCampaignDTO toDTO(PromotionCampaign entity) {
        if (entity == null) return null;
        PromotionCampaignDTO dto = new PromotionCampaignDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        return dto;
    }

    public static List<PromotionCampaignDTO> toDTOList(List<PromotionCampaign> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(PromotionCampaignMapper::toDTO).toList();
    }

    public static PromotionCampaign toEntity(PromotionCampaignDTO dto) {
        if (dto == null) return null;
        PromotionCampaign p = new PromotionCampaign();
        p.setId(dto.getId());
        p.setName(dto.getName());
        return p;
    }

    public static DiscountCouponDTO toDiscountCouponDTO(DiscountCoupon d) {
        DiscountCouponDTO dto = new DiscountCouponDTO();
        dto.setId(d.getId());
        dto.setCode(d.getCode());
        dto.setDescription(d.getDescription());
        dto.setDiscount_percentage(d.getDiscount_percentage());
        dto.setValid_until(d.getValid_until());
        dto.setActive(d.getActive());
        dto.setCampaignId(d.getPromotionCampaign().getId());
        return dto;
    }

    public static List<DiscountCouponDTO> toDiscountPromotionDTO(List<DiscountCoupon> coupons) {
        if (coupons == null) return List.of();
        return coupons.stream().map(PromotionCampaignMapper::toDiscountCouponDTO).toList();
    }

}
