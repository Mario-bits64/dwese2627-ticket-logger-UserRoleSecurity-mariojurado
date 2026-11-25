package org.iesalixar.daw2.dwese2627_ud04_examen.services;

import org.iesalixar.daw2.dwese2627_ud04_examen.daos.DiscountCouponDAO;
import org.iesalixar.daw2.dwese2627_ud04_examen.daos.PromotionCampaignDAO;
import org.iesalixar.daw2.dwese2627_ud04_examen.daos.ProvinceDAO;
import org.iesalixar.daw2.dwese2627_ud04_examen.daos.RegionDAO;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.*;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.DiscountCoupon;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.PromotionCampaign;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.Province;
import org.iesalixar.daw2.dwese2627_ud04_examen.entities.Region;
import org.iesalixar.daw2.dwese2627_ud04_examen.exceptions.DuplicateResourceException;
import org.iesalixar.daw2.dwese2627_ud04_examen.mappers.DiscountCouponMapper;
import org.iesalixar.daw2.dwese2627_ud04_examen.mappers.PromotionCampaignMapper;
import org.iesalixar.daw2.dwese2627_ud04_examen.mappers.ProvinceMapper;
import org.iesalixar.daw2.dwese2627_ud04_examen.mappers.RegionMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DiscountCouponServiceImpl implements DiscountCouponService{

    private static final Logger logger = LoggerFactory.getLogger(DiscountCouponServiceImpl.class);

    @Autowired
    private DiscountCouponDAO discountCouponDAO;

    @Autowired
    private PromotionCampaignDAO promotionCampaignDAO;


    @Override
    public Page<DiscountCouponDTO> list(Pageable pageable) {
        logger.info("Listing coupons with pagination: {}", pageable);

        Page<DiscountCouponDTO> coupons = discountCouponDAO.findAll(pageable)
                .map(DiscountCouponMapper::toDTO);

        logger.info("Retrieved {} provinces from a total of {}.",
                coupons.getNumberOfElements(), coupons.getTotalElements());

        return coupons;
    }

    @Override
    public List<PromotionCampaignDTO> listCampaignsForSelect() {
        logger.info("Listing all coupons for province selection.");

        List<PromotionCampaign> listCampaigns = promotionCampaignDAO.listAllPromotionCampaign();

        List<PromotionCampaignDTO> campaigns = PromotionCampaignMapper.toDTOList(listCampaigns);

        logger.info("Retrieved {} campaigns for coupons selection.", campaigns.size());

        return campaigns;
    }

    @Override
    public void create(DiscountCouponCreateDTO dto) {
        logger.info("Creating a new coupon with code: {}",
                dto.getCode());

        if (provinceDAO.existsProvinceByCode(dto.getCode())) {
            logger.warn("Cannot create province. Code: {} already exists.", dto.getCode());
            throw new DuplicateResourceException("province", "code", dto.getCode());
        }

        Province province = ProvinceMapper.toEntity(dto);

        provinceDAO.insertProvince(province);

        logger.info("Province creation completed for id: {}", province.getId());
    }

    @Override
    public void delete(Long id) {

    }
}
