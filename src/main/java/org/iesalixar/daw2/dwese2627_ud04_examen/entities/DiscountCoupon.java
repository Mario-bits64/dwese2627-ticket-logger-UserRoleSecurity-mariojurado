package org.iesalixar.daw2.dwese2627_ud04_examen.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data

@Entity
@Table(name = "discount_coupons")
public class DiscountCoupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // Campo que almacena el código de la región, normalmente una cadena corta que identifica la región.
    // Ejemplo: "01" para Andalucía.
    @Column(name = "code", nullable = false, length = 20) // Define la columna correspondiente en la tabla.
    private String code;


    // Campo que almacena el nombre completo de la región, como "Andalucía" o "Cataluña".
    @Column(name = "description", nullable = false, length = 255) // Define la columna correspondiente en la tabla.
    private String description;

    @Column(name = "discount_percentage", nullable = false) // Define la columna correspondiente en la tabla.
    private BigDecimal discount_percentage;

    @Column(name = "valid_until", nullable = false) // Define la columna correspondiente en la tabla.
    private Date valid_until;

    @Column(name = "active", nullable = false) // Define la columna correspondiente en la tabla.
    private Boolean active = Boolean.TRUE;

    @Column(name = "image_path") // Define la columna correspondiente en la tabla.
    private String image_path;

    //fk campaign_id
    @ManyToOne(fetch = FetchType.LAZY) // Relación de muchas provincias a una región.
    @JoinColumn(name = "campaign_id", nullable = false) // Clave foránea en la tabla provinces que referencia a la tabla regions.
    private PromotionCampaign promotionCampaign;

}
