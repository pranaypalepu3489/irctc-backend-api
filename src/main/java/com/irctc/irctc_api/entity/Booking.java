package com.irctc.irctc_api.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    private int bookingId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private User user;

    @ManyToOne
    @JoinColumn(name = "train_number")
    @JsonBackReference(value = "train-bookings")
    private Train train;

    private int seatsBooked;

    private String status;

    private String bookedAt;

    public Booking() {
    }

    public Booking(int bookingId,
                   User user,
                   Train train,
                   int seatsBooked,
                   String status,
                   String bookedAt) {

        this.bookingId = bookingId;
        this.user = user;
        this.train = train;
        this.seatsBooked = seatsBooked;
        this.status = status;
        this.bookedAt = bookedAt;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public void setSeatsBooked(int seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getBookedAt() {
        return bookedAt;
    }

    public void setBookedAt(String bookedAt) {
        this.bookedAt = bookedAt;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", user=" + user +
                ", train=" + train +
                ", seatsBooked=" + seatsBooked +
                ", status='" + status + '\'' +
                ", bookedAt='" + bookedAt + '\'' +
                '}';
    }
}