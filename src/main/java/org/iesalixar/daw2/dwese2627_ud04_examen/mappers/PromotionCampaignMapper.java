package org.iesalixar.daw2.dwese2627_ud04_examen.mappers;

import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.PromotionCampaignDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.ProvinceDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.RegionCreateDTO;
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

    public static ProvinceDTO toProvinceDTO(Province p) {
        if (p == null) return null;
        ProvinceDTO dto = new ProvinceDTO();
        dto.setId(p.getId());
        dto.setCode(p.getCode());
        dto.setName(p.getName());
        return dto;
    }


}
