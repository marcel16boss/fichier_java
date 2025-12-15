/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.fichiers.cli;

import gestion.fichiers.metier.Navigateur;
import gestion.fichiers.metier.Repertoire;

/**
 *
 * @author DELL
 */
public class CmTouch extends Commande{
    private String nom;

    @Override
    public void executer() {
        if(!Navigateur.getInstance().getRepertoireCourant().existeFichier(nom))
        Navigateur.getInstance().getRepertoireCourant().ajouterFichier(nom);
    }
    @Override
    public void setParametres(String[] parametres) {
        this.nom = parametres[0];
    }
    
}
