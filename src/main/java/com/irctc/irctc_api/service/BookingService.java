package com.irctc.irctc_api.service;

import com.irctc.irctc_api.entity.Booking;
import com.irctc.irctc_api.entity.Train;
import com.irctc.irctc_api.repository.BookingRepository;
import com.irctc.irctc_api.repository.TrainRepository;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final TrainRepository trainRepository;

    public BookingService(
            BookingRepository bookingRepository,
            TrainRepository trainRepository) {

        this.bookingRepository = bookingRepository;
        this.trainRepository = trainRepository;
    }

    public Booking bookTicket(Booking booking) {

        Train train = trainRepository
                .findById(
                        booking.getTrain().getTrainNumber()
                )
                .orElse(null);

        if (train == null) {
            throw new RuntimeException("Train not found");
        }

        if (train.getAvailableSeats()
                < booking.getSeatsBooked()) {

            throw new RuntimeException(
                    "Not enough seats available");
        }

        train.setAvailableSeats(
                train.getAvailableSeats()
                        - booking.getSeatsBooked());

        trainRepository.save(train);

        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(int bookingId) {

        Booking booking = bookingRepository
                .findById(bookingId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Booking not found"));

        Train train = trainRepository
                .findById(
                        booking.getTrain().getTrainNumber()
                )
                .orElseThrow(() ->
                        new RuntimeException(
                                "Train not found"));

        train.setAvailableSeats(
                train.getAvailableSeats()
                        + booking.getSeatsBooked());

        trainRepository.save(train);

        booking.setStatus("CANCELLED");

        return bookingRepository.save(booking);
    }
}