package org.iesalixar.daw2.dwese2627_ud04_examen.dtos;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.PromotionCampaign;

import java.math.BigDecimal;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiscountCouponDTO {
    private Long id;
    private String code;
    private String description;
    private BigDecimal discount_percentage;
    private Date valid_until;
    private Boolean active = Boolean.TRUE;
    private String image_path;
    private PromotionCampaign promotionCampaign;
}
