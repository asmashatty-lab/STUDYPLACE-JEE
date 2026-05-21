package com.miniprojet.managedbeans;

import com.miniprojet.entities.Place;
import com.miniprojet.entities.Reservation;
import com.miniprojet.services.PlaceService;
import com.miniprojet.services.ReservationService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

@ManagedBean(name = "reservationMB")
@ViewScoped
public class ReservationMB implements Serializable {

    private Reservation reservation = new Reservation();
    private List<Reservation> reservations = new ArrayList<Reservation>();
    private List<Place> places = new ArrayList<Place>();
    private String message;
    private boolean loaded;

    @EJB
    private ReservationService service;

    @EJB
    private PlaceService placeService;

    public void lister() {
        try {
            reservations = service.lister();
            places = placeService.lister();
        } catch (Exception e) {
            message = "Erreur liste reservations : " + e.getMessage();
        }
        loaded = true;
    }

    public String nouveau() {
        reservation = new Reservation();
        reservation.setStatut("ACTIVE");
        message = "";
        return "reservations?faces-redirect=true";
    }

    public void ajouter() {
        try {
            service.ajouter(reservation);
            nouveau();
            message = "Reservation ajoutee avec succes";
            lister();
        } catch (Exception e) {
            message = "Erreur ajout : " + e.getMessage();
        }
    }

    public void modifier() {
        try {
            service.modifier(reservation);
            nouveau();
            message = "Reservation modifiee avec succes";
            lister();
        } catch (Exception e) {
            message = "Erreur modification : " + e.getMessage();
        }
    }

    public void select() {
        message = "Reservation selectionnee";
    }

    public void delete() {
        try {
            service.supprimer(reservation.getId());
            nouveau();
            message = "Reservation supprimee avec succes";
            lister();
        } catch (Exception e) {
            message = "Erreur suppression : " + e.getMessage();
        }
    }

    public String[] getStatuts() {
        return new String[] { "ACTIVE", "TERMINEE", "ANNULEE", "EN_ATTENTE" };
    }

    public Reservation getReservation() {
        return reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }

    public List<Reservation> getReservations() {
        if (!loaded) {
            lister();
        }
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public List<Place> getPlaces() {
        if (!loaded) {
            lister();
        }
        return places;
    }

    public void setPlaces(List<Place> places) {
        this.places = places;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
