package com.example.service_spt;

import com.example.service_spt.Seat;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class SeatRepository {
    
    private final List<Seat> seats = new ArrayList<>();
}

