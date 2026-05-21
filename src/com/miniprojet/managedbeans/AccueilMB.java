package com.miniprojet.managedbeans;

import java.io.Serializable;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

@ManagedBean(name = "accueilMB")
@ViewScoped
public class AccueilMB implements Serializable {
    private String titre = "Mini Projet StudyPlace";

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }
}
