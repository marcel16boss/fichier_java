/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.fichiers.cli;

import gestion.fichiers.metier.Navigateur;
import gestion.fichiers.metier.Repertoire;
import java.io.FileNotFoundException;

/**
 *
 * @author DELL
 */
public class CmCD extends Commande{
    private String nom;
    
      @Override
    public void executer() {
        try{
            Navigateur.getInstance().changerRepertoire(nom);
        }catch(FileNotFoundException e){
            System.out.println(e.getMessage());
        }       
    }

    @Override
    public void setParametres(String[] parametres) {
        this.nom = parametres[0];
    }
    

    
    
}
