package com.example.service_spt;

import com.example.service_spt.Seat;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Repository
public class SeatRepository {
    
    private final List<Seat> seats = new ArrayList<>();
    public SeatRepository() {

        seats.add(new Seat(
            "S001",
            "テーブル席1",
            4,
            Seat.SeatType.TABLE,
            Seat.SeatStatus.AVAILABLE
        ));

        seats.add(new Seat(
            "S002",
            "テーブル席2",
            2,
            Seat.SeatType.TABLE,
            Seat.SeatStatus.AVAILABLE
        ));

        seats.add(new Seat(
            "S003",
            "カウンター席1",
            1,
            Seat.SeatType.COUNTER,
            Seat.SeatStatus.SEATED
        ));

        seats.add(new Seat(
            "S004",
            "個室1",
            6,
            Seat.SeatType.PRIVATE,
            Seat.SeatStatus.RESERVED
        ));
    }

    public List<Seat> findAll() {
        return new ArrayList<>(seats);
    }

    public List<Seat> findAvailableSeats() {

        List<Seat> availableSeats = new ArrayList<>();

        for (Seat seat : seats) {
            if (seat.getStatus() == Seat.SeatStatus.AVAILABLE) {
                availableSeats.add(seat);
            }
        }

        return availableSeats;
    }

     public Optional<Seat> findById(String id) {

        for (Seat seat : seats) {
            if (seat.getId().equals(id)) {
                return Optional.of(seat);
            }
        }

        return Optional.empty();
    }

     public boolean updateStatus(
            String id,
            Seat.SeatStatus status) {

        Optional<Seat> seatOptional = findById(id);

        if (seatOptional.isEmpty()) {
            return false;
        }

        seatOptional.get().setStatus(status);
        return true;
    }

}

