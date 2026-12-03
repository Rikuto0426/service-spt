package com.example.service_spt;

import com.example.service_spt.Seat;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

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

}

