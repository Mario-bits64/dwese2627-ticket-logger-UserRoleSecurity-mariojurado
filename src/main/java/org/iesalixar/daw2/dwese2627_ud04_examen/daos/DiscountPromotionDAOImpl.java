package org.iesalixar.daw2.dwese2627_ud04_examen.daos;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.DiscountCoupon;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.PromotionCampaign;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.Region;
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
public class DiscountPromotionDAOImpl implements DiscountPromotionDAO {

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

        String hql = "SELECT r FROM Region r";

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
        TypedQuery<Region> query = entityManager.createQuery(hql, Region.class);

        // Aplicamos la paginación a la consulta.
        if (pageable.isPaged()) {
            query.setFirstResult(Math.toIntExact(pageable.getOffset()));
            query.setMaxResults(pageable.getPageSize());
        }

        List<Region> regions = query.getResultList();

        // Obtenemos el número total de regiones de la base de datos.
        String countHql = "SELECT COUNT(r) FROM Region r";
        Long total = entityManager.createQuery(countHql, Long.class).getSingleResult();

        logger.info("Retrieved {} regions from a total of {}.", regions.size(), total);

        // Construimos y devolvemos la página de resultados.
        return new PageImpl<>(regions, pageable, total);
    }

    @Override
    public void insertDiscountCoupon(DiscountCoupon discountCoupon) {

    }

    @Override
    public void deleteDiscountCoupon(Long id) {

    }
}
