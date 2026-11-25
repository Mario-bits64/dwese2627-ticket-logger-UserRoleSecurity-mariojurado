package org.iesalixar.daw2.dwese2627_ud04_examen.daos;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.PromotionCampaign;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.Province;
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
public class PromotionCampaignDAOImpl implements PromotionCampaignDAO {

    private static final Logger logger = LoggerFactory.getLogger(RegionDAOImpl.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<PromotionCampaign> listAllPromotionCampaign() {
        logger.info("Listing all campaigns from the database.");
        String hql = "SELECT p FROM PromotionCampaign p";
        List<PromotionCampaign> promotionCampaigns = entityManager.createQuery(hql, PromotionCampaign.class).getResultList();
        logger.info("Retrieved {} campaings from the database.", promotionCampaigns.size());
        return promotionCampaigns;
    }

    @Override
    public Page<PromotionCampaign> findAll(Pageable pageable) {
        logger.info("Listing campaigns with pagination and sorting: {}", pageable);

        String hql = "SELECT p FROM PromotionCampaign p LEFT JOIN FETCH p.coupons d";

        // Construimos la cláusula ORDER BY a partir de la ordenación solicitada.
        List<String> orders = new ArrayList<>();

        for (Sort.Order order : pageable.getSort()) {

            // Validamos las propiedades permitidas para la ordenación.
            String property = switch (order.getProperty()) {
                case "id" -> "p.id";
                case "code" -> "p.code";
                case "name" -> "p.name";
                case "region.name" -> "r.name";
                default -> throw new IllegalArgumentException(
                        "Invalid sorting property: " + order.getProperty());
            };

            orders.add(property + (order.isAscending() ? " ASC" : " DESC"));
        }

        // Añadimos el ID para garantizar una ordenación estable.
        if (pageable.getSort().getOrderFor("id") == null) {
            orders.add("p.id ASC");
        }

        hql += " ORDER BY " + String.join(", ", orders);

        // Creamos la consulta de recuperación de provincias.
        TypedQuery<PromotionCampaign> query = entityManager.createQuery(hql, PromotionCampaign.class);

        // Aplicamos la paginación a la consulta.
        if (pageable.isPaged()) {
            query.setFirstResult(Math.toIntExact(pageable.getOffset()));
            query.setMaxResults(pageable.getPageSize());
        }

        List<PromotionCampaign> promotionCampaigns = query.getResultList();

        // Obtenemos el número total de provincias de la base de datos.
        String countHql = "SELECT COUNT(p) FROM PromotionCampaing p";
        Long total = entityManager.createQuery(countHql, Long.class).getSingleResult();

        logger.info("Retrieved {} campaings from a total of {}.", promotionCampaigns.size(), total);

        // Construimos y devolvemos la página de resultados.
        return new PageImpl<>(promotionCampaigns, pageable, total);
    }

    @Override
    public void insertPromotionCampaign(PromotionCampaign promotionCampaign) {
        logger.info("Inserting campaign with id: {}, name: {}",
                promotionCampaign.getId(),
                promotionCampaign.getName()
        );
        entityManager.persist(promotionCampaign);
        logger.info("Inserted province with ID: {}", promotionCampaign.getId());
    }

    @Override
    public void deletePromotionCampaign(Long id) {
        logger.info("Deleting campaign with id: {}", id);
        PromotionCampaign promotionCampaign= entityManager.find(PromotionCampaign.class, id);
        if (promotionCampaign != null) {
            entityManager.remove(promotionCampaign);
            logger.info("Deleted campaign with id: {}", id);
        } else {
            logger.warn("Campaign with id: {} not found.", id);
        }
    }
}
