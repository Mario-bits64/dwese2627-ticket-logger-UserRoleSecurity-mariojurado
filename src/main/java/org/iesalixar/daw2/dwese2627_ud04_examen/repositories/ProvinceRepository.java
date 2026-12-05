package org.iesalixar.daw2.dwese2627_ud04_examen.repositories;

import org.iesalixar.daw2.dwese2627_ud04_examen.entities.Province;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProvinceRepository extends JpaRepository<Province, Long> {

    // Comprobaciones de existencia
    boolean existsByCode(String code);
    boolean existsByCodeAndIdNot(String code, Long id);

}
