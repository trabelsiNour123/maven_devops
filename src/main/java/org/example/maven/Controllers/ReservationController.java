package org.example.maven.Controllers;
import org.example.maven.entities.Reservation;
import org.example.maven.Services.IReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

    @RestController
    @RequestMapping("/reservation")
    public class ReservationController {

        @Autowired
        private IReservationService reservationService;
        @GetMapping
        public List<Reservation> getAllReservations() {
            return reservationService.retrieveAllReservation();
        }
        @GetMapping("/{id}")
        public Reservation getReservationById(@PathVariable String id) {
            return reservationService.retrieveReservation(id);
        }
        @PutMapping
        public Reservation updateReservation(@RequestBody Reservation reservation) {
            return reservationService.updateReservation(reservation);
        }
        @PostMapping
        public Reservation addReservation(@RequestBody Reservation reservation) {
            return reservationService.updateReservation(reservation);
        }
}
