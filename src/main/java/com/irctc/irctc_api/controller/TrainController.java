package com.irctc.irctc_api.controller;

import com.irctc.irctc_api.entity.Train;
import com.irctc.irctc_api.service.TrainService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@RestController
public class TrainController {

    private final TrainService trainService;

    public TrainController(TrainService trainService) {
        this.trainService = trainService;
    }

    @GetMapping("/trains")
    public List<Train> getAllTrains() {
        return trainService.getAllTrains();
    }
    @GetMapping("/trains/search")
    public List<Train> searchTrains(
            @RequestParam String source,
            @RequestParam String destination) {

        return trainService.searchTrains(
                source,
                destination
        );
    }
}