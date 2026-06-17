package com.irctc.irctc_api.repository;

import com.irctc.irctc_api.entity.Train;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TrainRepository
        extends JpaRepository<Train, Integer> {
    List<Train> findBySourceAndDestination(
            String source,
            String destination
    );

}