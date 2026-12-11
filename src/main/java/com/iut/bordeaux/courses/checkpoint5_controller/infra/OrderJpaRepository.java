package com.iut.bordeaux.courses.checkpoint5_controller.infra;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderJpaRepository extends JpaRepository<OrderEntity, Long> {

    boolean existsByProduct(String product);

    void deleteByProduct(String product);

}
