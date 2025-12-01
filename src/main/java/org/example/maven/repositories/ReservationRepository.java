package org.example.maven.repositories;

import org.example.maven.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> retrieveAllReservation();
    Reservation retrieveReservation (String idReservation);
}
