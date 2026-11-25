package org.iesalixar.daw2.dwese2627_ud04_examen.dtos;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.*;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.DiscountCoupon;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PromotionCampaignDTO {
    private Long id;
    private String name;
}
