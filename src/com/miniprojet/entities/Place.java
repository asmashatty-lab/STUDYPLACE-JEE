package com.miniprojet.entities;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "place")
public class Place implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "numero", nullable = false, length = 20)
    private String numero;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "salle_id", nullable = false)
    private Salle salle;

    @Transient
    private int salleId;

    @Transient
    private String salleNom;

    @Column(name = "statut")
    private String statut = "LIBRE";

    @Column(name = "equipements")
    private String equipements;

    public Place() {
    }

    public Place(int id, String numero, int salleId, String salleNom, String statut, String equipements) {
        this.id = id;
        this.numero = numero;
        this.salleId = salleId;
        this.salleNom = salleNom;
        this.statut = statut;
        this.equipements = equipements;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
        if (salle != null) {
            this.salleId = salle.getId();
            this.salleNom = salle.getNom();
        }
    }

    public int getSalleId() {
        if (salle != null) {
            return salle.getId();
        }
        return salleId;
    }

    public void setSalleId(int salleId) {
        this.salleId = salleId;
    }

    public String getSalleNom() {
        if (salle != null) {
            return salle.getNom();
        }
        return salleNom;
    }

    public void setSalleNom(String salleNom) {
        this.salleNom = salleNom;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getEquipements() {
        return equipements;
    }

    public void setEquipements(String equipements) {
        this.equipements = equipements;
    }
}
