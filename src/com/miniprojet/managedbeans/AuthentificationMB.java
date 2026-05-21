package com.miniprojet.managedbeans;

import com.miniprojet.services.AuthentificationService;
import java.io.Serializable;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;

@ManagedBean(name = "authentificationMB")
@SessionScoped


public class AuthentificationMB implements Serializable {

    private String login;
    private String motDePasse;
    private String nomUtilisateur;
    private String message;
    private boolean connecte;

    @EJB
    private AuthentificationService service;

    public String connecter() {
        if (service.verifierUtilisateur(login, motDePasse)) {
            connecte = true;
            nomUtilisateur = login;
            message = "";
            FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("connecte", true);
            return "/accueil?faces-redirect=true";
        }

        connecte = false;
        message = "Login ou mot de passe incorrect";
        return null;
    }

    public String deconnecter() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/login?faces-redirect=true";
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isConnecte() {
        return connecte;
    }

    public void setConnecte(boolean connecte) {
        this.connecte = connecte;
    }
}
