package org.iesalixar.daw2.dwese2627_ud04_examen.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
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

    @Column(name = "discount_percentage", nullable = false) // Define la columna correspondiente en la tabla.
    private BigDecimal discount_percentage;

    /**
     * Lista de provincias pertenecientes a la región.
     * - LAZY: no se cargan hasta que se accede a 'provinces'.
     * - mappedBy: el dueño de la relación es Province.region.
     * - Con cascade ALL: Así se borrarían las provincias asociadas a la región si se elimina la región.
     */
    @OneToMany(
            mappedBy = "region",
            fetch = FetchType.LAZY,
            cascade = {CascadeType.ALL},
            orphanRemoval = false
    )
    @ToString.Exclude                // Evita bucles en toString()
    @EqualsAndHashCode.Exclude       // Evita ciclos en equals/hashCode
    private List<Province> provinces = new ArrayList<>();


    /**
     * Este es un constructor personalizado que no incluye el campo `id`.
     * Se utiliza para crear instancias de `Region` cuando no es necesario o no se conoce el `id` de la región
     * (por ejemplo, antes de insertar la región en la base de datos, donde el `id` es autogenerado).
     * @param code Código de la región.
     * @param name Nombre de la región.
     */
    public Region(String code, String name) {
        this.code = code;
        this.name = name;
    }
}
