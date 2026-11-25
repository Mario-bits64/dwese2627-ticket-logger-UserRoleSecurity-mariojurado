package org.iesalixar.daw2.dwese2627_ud04_examen.dtos;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.PromotionCampaign;

import java.math.BigDecimal;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DiscountCouponCreateDTO {
    private Long id;

    @NotEmpty
    @Size(min = 3, max = 20)
    private String code;

    @NotNull
    @Size(max = 100)
    private String description;

    @NotNull
    @DecimalMin()
    @DecimalMax()
    private BigDecimal discount_percentage;

    @NotNull
    private Date valid_until;

    @NotNull
    private Boolean active = Boolean.TRUE;
    private String image_path;
    private PromotionCampaign promotionCampaign;
}
