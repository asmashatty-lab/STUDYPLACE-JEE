package com.miniprojet.managedbeans;

import com.miniprojet.entities.Place;
import com.miniprojet.entities.Salle;
import com.miniprojet.services.PlaceService;
import com.miniprojet.services.SalleService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

@ManagedBean(name = "placeMB")
@ViewScoped
public class PlaceMB implements Serializable {

    private Place place = new Place();
    private List<Place> places = new ArrayList<Place>();
    private List<Salle> salles = new ArrayList<Salle>();
    private String message;
    private boolean loaded;

    @EJB
    private PlaceService service;

    @EJB
    private SalleService salleService;

    public void lister() {
        try {
            places = service.lister();
            salles = salleService.lister();
        } catch (Exception e) {
            message = "Erreur liste places : " + e.getMessage();
        }
        loaded = true;
    }

    public void nouveau() {
        place = new Place();
        place.setStatut("LIBRE");
        message = "";
    }

    public void ajouter() {
        try {
            service.ajouter(place);
            nouveau();
            message = "Place ajoutee avec succes";
            lister();
        } catch (Exception e) {
            message = "Erreur ajout : " + e.getMessage();
        }
    }

    public void modifier() {
        try {
            service.modifier(place);
            nouveau();
            message = "Place modifiee avec succes";
            lister();
        } catch (Exception e) {
            message = "Erreur modification : " + e.getMessage();
        }
    }

    public void select() {
        message = "Place selectionnee";
    }

    public void delete() {
        try {
            service.supprimer(place.getId());
            nouveau();
            message = "Place supprimee avec succes";
            lister();
        } catch (Exception e) {
            message = "Erreur suppression : " + e.getMessage();
        }
    }

    public String[] getStatuts() {
        return new String[] { "LIBRE", "OCCUPEE", "HORS_SERVICE" };
    }

    public Place getPlace() {
        return place;
    }

    public void setPlace(Place place) {
        this.place = place;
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

    public List<Salle> getSalles() {
        if (!loaded) {
            lister();
        }
        return salles;
    }

    public void setSalles(List<Salle> salles) {
        this.salles = salles;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
