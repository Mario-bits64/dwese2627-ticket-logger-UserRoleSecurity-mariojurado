package org.iesalixar.daw2.dwese2627_ud04_examen.services;

import org.iesalixar.daw2.dwese2627_ud04_examen.daos.ProvinceDAO;
import org.iesalixar.daw2.dwese2627_ud04_examen.daos.RegionDAO;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.DiscountCouponCreateDTO;
import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.DiscountCouponDTO;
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

    private static final Logger logger = LoggerFactory.getLogger(ProvinceServiceImpl.class);

    @Autowired
    private ProvinceDAO provinceDAO;

    @Autowired
    private RegionDAO regionDAO;


    @Override
    public Page<DiscountCouponDTO> list(Pageable pageable) {
        return null;
    }

    @Override
    public List<DiscountCouponDTO> listCouponsForSelect() {
        return List.of();
    }

    @Override
    public void create(DiscountCouponCreateDTO dto) {

    }

    @Override
    public void delete(Long id) {

    }
}
