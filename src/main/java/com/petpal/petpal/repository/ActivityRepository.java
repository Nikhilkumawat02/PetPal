package com.petpal.petpal.repository;

import com.petpal.petpal.entity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ActivityRepository
        extends JpaRepository<Activity, Long> {

    List<Activity> findByPetIdOrderByCreatedAtDesc(Long petId);
}
