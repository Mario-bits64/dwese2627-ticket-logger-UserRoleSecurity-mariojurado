package org.iesalixar.daw2.dwese2627_ud04_examen.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PromotionCampaignCreateDTO {
    private Long id;

    @NotBlank
    @Size(max = 100)
    private String name;
}
