package org.example.maven.Services;

import org.example.maven.entities.Reservation;

import java.util.List;
public interface IReservationService  {
        List<Reservation> retrieveAllReservation();
        Reservation updateReservation(Reservation res);
        Reservation retrieveReservation(String idReservation);

}
