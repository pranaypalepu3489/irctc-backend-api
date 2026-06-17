package com.irctc.irctc_api.repository;

import com.irctc.irctc_api.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository
        extends JpaRepository<Booking, Integer> {

}