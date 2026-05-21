package com.miniprojet.services;

import com.miniprojet.entities.Place;
import com.miniprojet.entities.Reservation;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class ReservationService {

    @PersistenceContext(unitName = "StudyPlacePU")
    private EntityManager em;

    public void ajouter(Reservation reservation) {
        Place place = em.find(Place.class, reservation.getPlaceId());
        reservation.setPlace(place);
        em.persist(reservation);
    }

    public void modifier(Reservation reservation) {
        Place place = em.find(Place.class, reservation.getPlaceId());
        reservation.setPlace(place);
        em.merge(reservation);
    }

    public void supprimer(int id) {
        Reservation reservation = em.find(Reservation.class, id);
        if (reservation != null) {
            em.remove(reservation);
        }
    }

    public List<Reservation> lister() {
        return em.createQuery(
                "SELECT r FROM Reservation r "
                        + "LEFT JOIN FETCH r.place p "
                        + "LEFT JOIN FETCH p.salle "
                        + "ORDER BY r.dateDebut DESC",
                Reservation.class).getResultList();
    }
}
