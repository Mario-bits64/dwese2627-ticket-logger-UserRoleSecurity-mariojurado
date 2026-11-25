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
    @Digits(integer = 2, fraction = 3)
    @DecimalMin(value = "0.000", inclusive = false)
    @DecimalMax(value = "100")
    private BigDecimal discount_percentage;

    @NotNull
    private Date valid_until;

    @NotNull
    private Boolean active = Boolean.TRUE;

    @NotNull
    @Min(1)
    private Long campaignId;
}
