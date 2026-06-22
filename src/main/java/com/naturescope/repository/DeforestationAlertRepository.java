package com.naturescope.repository;

import com.naturescope.entity.DeforestationAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeforestationAlertRepository extends JpaRepository<DeforestationAlert,String> {
}
