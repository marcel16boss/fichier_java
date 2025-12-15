/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.fichiers.metier;

/**
 *
 * @author DELL
 */
public class FichierSimple extends Fichier {
    private static final Long serialVersionUID = 2156748389L;
    private int taille;
    private String donnee;
    
     public FichierSimple(){
        
    }
    
    public FichierSimple (String nom, Repertoire repertoireParent){
        super (nom,repertoireParent);
    }

    @Override
    public int getTaille() {
       return donnee.length();
    }
    public boolean estRepertoire(){
        return false;
    }

    
    
}
