package com.irctc.irctc_api.service;

import com.irctc.irctc_api.entity.Train;
import com.irctc.irctc_api.repository.TrainRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainService {

    private final TrainRepository trainRepository;

    public TrainService(TrainRepository trainRepository) {
        this.trainRepository = trainRepository;
    }

    public List<Train> getAllTrains() {
        return trainRepository.findAll();
    }
    public List<Train> searchTrains(
            String source,
            String destination) {

        return trainRepository
                .findBySourceAndDestination(
                        source,
                        destination
                );
    }
}