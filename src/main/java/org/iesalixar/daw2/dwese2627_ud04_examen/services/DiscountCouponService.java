package org.iesalixar.daw2.dwese2627_ud04_examen.services;

import org.iesalixar.daw2.dwese2627_ud04_examen.dtos.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface DiscountCouponService {

    Page<DiscountCouponDTO> list(Pageable pageable);
    List<DiscountCouponDTO> listCouponsForSelect();
    void create(DiscountCouponCreateDTO dto);
    void delete(Long id);
}
