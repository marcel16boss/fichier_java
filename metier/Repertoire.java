/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.fichiers.metier;

import java.io.FileNotFoundException;
import java.nio.file.FileSystemNotFoundException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DELL
 */
public class Repertoire extends Fichier {
    private static final Long serialVersionUID = 2156748389L;
    private List<Fichier> fichiers = new ArrayList<>();
    
    public Repertoire(){
        
    }
    
    public Repertoire (String nom, Repertoire repertoireParent){
        super (nom,repertoireParent);
    }
    
    public void ajouterRepertoire(String nom){
        new Repertoire(nom, this);
    }
    
    public void ajouterFichier(String nom){
        new FichierSimple(nom, this);
    }
    
    public boolean existeFichier (String nom){
        for (Fichier f : fichiers){
            if (f.getNom().equals(nom) && estRepertoire()){
                return true;
            }
        }
        return false;
    }
    
//    private boolean existeFichier(String nom, boolean estRepertoire){
//        if (nom == null){
//            return false;
//        }
//        for (Fichier f : fichiers){
//            if (es)
//        }
//    }
//    
    public boolean estRepertoire(){
        return true;
    }
    
    public Repertoire getRepertoire (String nom) throws FileNotFoundException{
        if (nom.equals("..")){
            return this.getReperetoireParent();
        }
        for (Fichier f : fichiers){
            if (f.getNom().equals(nom) && f.estRepertoire()){
                return (Repertoire) f;
            }
        }
        throw new FileNotFoundException("Repertoire '" + nom + "' non trouvé");
    }
    
    public void afficherContenu(){
        for (Fichier fichier : fichiers){
            System.out.print(fichier.getNom()+ "\t");
        }
    }

    @Override
    public int getTaille() {
        int taille = 0; 
        for (Fichier fichier : fichiers){
            taille +=fichier.getTaille();
            
        }
       return taille;
    }
    
    public List<Fichier> getFichier (){
        return this.fichiers;
    }
    
//    public List<Fichier> removeFichier(){
//        return fichiers.remove(this);
//    }
//    
//    
//    public void removeFchiers(String nom){
//        for (Fichier f : fichiers){
//            if (f.getNom().equals(nom)){
//                
//            }
//        }
//    }
    
    public void rechercherRepertoire (String nom) throws FileNotFoundException{
        int i = 0;
        for(Fichier f : fichiers){
            if (f.getNom() == nom){
                int a = i;
            }
        i++;   
        }
    throw new FileNotFoundException("Repertoire"+ nom +"non trouvé");
    }
    
    public Repertoire supprimerFichier (String nom)  throws FileNotFoundException{
        Fichier[] tabFichiers = fichiers.stream()
                          .toArray(Fichier[]::new);
        if (!existeFichier(nom)){
            throw new FileNotFoundException("Fichier "+ nom +" non trouvé");
        }
        
        for (Fichier f: tabFichiers){      
            if (f.getNom().equals(nom)){
                fichiers.remove(f);
                break;
            }
        } 
        
        return this;

    }
}
