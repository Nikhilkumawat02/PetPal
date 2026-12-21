package com.petpal.petpal.repository;

import com.petpal.petpal.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface InventoryRepository
        extends JpaRepository<Inventory, Long> {

    List<Inventory> findByPetId(Long petId);

    Optional<Inventory> findByPetIdAndItemId(
        Long petId, Long itemId
    );
}
