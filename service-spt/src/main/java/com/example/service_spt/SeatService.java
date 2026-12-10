package com.example.service_spt;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SeatService {
    
    private  final SeatRepository seatRepository;

    public SeatService(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    public List<Seat> getAllSeats() {
        return seatRepository.findAll();
    }

    public List<Seat> getAvailableSeats() {
        return seatRepository.findAvailableSeats();
    }

    public List<Seat> findSeatsForPeople(int people) {

        if (people <= 0) {
            return List.of();
        }

        return seatRepository.findAvailableSeats()
                .stream()
                .filter(seat -> seat.getCapacity() >= people)
                .sorted((seat1, seat2) ->
                    Integer.compare(seat1.getCapacity(),seat2.getCapacity())
                )
                .toList();
    }

    public boolean changeSeatStatus(
            String seatId,
            Seat.SeatStatus status) {

        Optional<Seat> seatOptional =
                seatRepository.findById(seatId);

        if (seatOptional.isEmpty() || status == null) {
            return false;
        }

        seatOptional.get().setStatus(status);

        return true;
    }
}
