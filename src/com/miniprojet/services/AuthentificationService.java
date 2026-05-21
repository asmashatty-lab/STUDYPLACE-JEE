package com.miniprojet.services;

import javax.ejb.Stateless;

@Stateless
public class AuthentificationService {

    public boolean verifierUtilisateur(String login, String motDePasse) {
        return ("admin".equals(login) && "admin".equals(motDePasse))
                || ("iset".equals(login) && "rades".equals(motDePasse));
    }
}
