package com.miniprojet.managedbeans;

import com.miniprojet.entities.Salle;
import com.miniprojet.services.SalleService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

@ManagedBean(name = "salleMB")
@ViewScoped
public class SalleMB implements Serializable {

    private Salle salle = new Salle();
    private List<Salle> salles = new ArrayList<Salle>();
    private String message;
    private boolean loaded;

    @EJB
    private SalleService service;

    public void lister() {
        try {
            salles = service.lister();
        } catch (Exception e) {
            message = "Erreur liste salles : " + e.getMessage();
        }
        loaded = true;
    }

    public void nouveau() {
        salle = new Salle();
        salle.setActive(true);
        message = "";
    }

    public void ajouter() {
        try {
            service.ajouter(salle);
            nouveau();
            message = "Salle ajoutee avec succes";
            lister();
        } catch (Exception e) {
            message = "Erreur ajout : " + e.getMessage();
        }
    }

    public void modifier() {
        try {
            service.modifier(salle);
            nouveau();
            message = "Salle modifiee avec succes";
            lister();
        } catch (Exception e) {
            message = "Erreur modification : " + e.getMessage();
        }
    }

    public void select() {
        message = "Salle selectionnee";
    }

    public void delete() {
        try {
            service.supprimer(salle.getId());
            nouveau();
            message = "Salle supprimee avec succes";
            lister();
        } catch (Exception e) {
            message = "Erreur suppression : " + e.getMessage();
        }
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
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
