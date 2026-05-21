package com.miniprojet.services;

import com.miniprojet.entities.Place;
import com.miniprojet.entities.Salle;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class PlaceService {

    @PersistenceContext(unitName = "StudyPlacePU")
    private EntityManager em;

    public void ajouter(Place place) {
        Salle salle = em.find(Salle.class, place.getSalleId());
        place.setSalle(salle);
        em.persist(place);
    }

    public void modifier(Place place) {
        Salle salle = em.find(Salle.class, place.getSalleId());
        place.setSalle(salle);
        em.merge(place);
    }

    public void supprimer(int id) {
        Place place = em.find(Place.class, id);
        if (place != null) {
            em.remove(place);
        }
    }

    public List<Place> lister() {
        return em.createQuery(
                "SELECT p FROM Place p LEFT JOIN FETCH p.salle ORDER BY p.salle.nom, p.numero",
                Place.class).getResultList();
    }
}
