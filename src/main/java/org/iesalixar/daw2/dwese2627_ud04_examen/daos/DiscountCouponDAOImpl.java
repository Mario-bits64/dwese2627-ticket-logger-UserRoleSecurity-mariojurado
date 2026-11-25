package org.iesalixar.daw2.dwese2627_ud04_examen.daos;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.DiscountCoupon;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.PromotionCampaign;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@Transactional
public class DiscountCouponDAOImpl implements DiscountCouponDAO {

    private static final Logger logger = LoggerFactory.getLogger(RegionDAOImpl.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<DiscountCoupon> listAllDiscountCoupons() {
        logger.info("Listing all coupons from the database.");
        String hql = "SELECT d FROM DiscountCoupon d";
        List<DiscountCoupon> discountCoupons = entityManager.createQuery(hql, DiscountCoupon.class).getResultList();
        logger.info("Retrieved {} coupons from the database.", discountCoupons.size());
        return discountCoupons;
    }

    @Override
    public Page<DiscountCoupon> findAll(Pageable pageable) {
        logger.info("Listing regions with pagination and sorting: {}", pageable);

        String hql = "SELECT d FROM DiscountCoupon d";

        // Construimos la cláusula ORDER BY a partir de la ordenación solicitada.
        List<String> orders = new ArrayList<>();

        for (Sort.Order order : pageable.getSort()) {

            // Validamos las propiedades permitidas para la ordenación.
            String property = switch (order.getProperty()) {
                case "id" -> "r.id";
                case "code" -> "r.code";
                case "name" -> "r.name";
                default -> throw new IllegalArgumentException(
                        "Invalid sorting property: " + order.getProperty());
            };

            orders.add(property + (order.isAscending() ? " ASC" : " DESC"));
        }

        // Añadimos el ID para garantizar una ordenación estable.
        if (pageable.getSort().getOrderFor("id") == null) {
            orders.add("r.id ASC");
        }

        hql += " ORDER BY " + String.join(", ", orders);

        // Creamos la consulta de recuperación de regiones.
        TypedQuery<DiscountCoupon> query = entityManager.createQuery(hql, DiscountCoupon.class);

        // Aplicamos la paginación a la consulta.
        if (pageable.isPaged()) {
            query.setFirstResult(Math.toIntExact(pageable.getOffset()));
            query.setMaxResults(pageable.getPageSize());
        }

        List<DiscountCoupon> discountCoupons = query.getResultList();

        // Obtenemos el número total de regiones de la base de datos.
        String countHql = "SELECT COUNT(d) FROM DiscountCoupon d";
        Long total = entityManager.createQuery(countHql, Long.class).getSingleResult();

        logger.info("Retrieved {} coupons from a total of {}.", discountCoupons.size(), total);

        // Construimos y devolvemos la página de resultados.
        return new PageImpl<>(discountCoupons, pageable, total);
    }

    @Override
    public void insertDiscountCoupon(DiscountCoupon discountCoupon) {
        logger.info("Inserting discount with id: {}, code: {}, description: {}, discount_percentage: {}, valid_until: {}, active: {}, image_path: {}, campaign_id: {}",
                discountCoupon.getId(),
                discountCoupon.getCode(),
                discountCoupon.getDescription(),
                discountCoupon.getDiscount_percentage(),
                discountCoupon.getValid_until(),
                discountCoupon.getActive(),
                discountCoupon.getImage_path(),
                discountCoupon.getPromotionCampaign().getId()
        );
        entityManager.persist(discountCoupon);
        logger.info("Inserted coupon with ID: {}", discountCoupon.getId());
    }

    @Override
    public void deleteDiscountCoupon(Long id) {
        logger.info("Deleting campaign with id: {}", id);
        DiscountCoupon discountCoupon= entityManager.find(DiscountCoupon.class, id);
        if (discountCoupon != null) {
            entityManager.remove(discountCoupon);
            logger.info("Deleted coupon with id: {}", id);
        } else {
            logger.warn("Coupon with id: {} not found.", id);
        }
    }
}
