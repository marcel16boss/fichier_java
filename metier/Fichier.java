/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.fichiers.metier;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author DELL
 */
public abstract class Fichier implements Serializable {
    @Serial
    private static final Long serialVersionUID = 2156748389L;
    private static Repertoire root = new Repertoire ("", null);
    public static final String chemin = "C:\\Mes Dossiers\\MY COURSES\\Semestre 3\\Nouveau dossier\\getion_fichier.ser";
    private LocalDate dateCreation;
    
    private String nom;
    private Repertoire repertoireParent;
    
    
    public Fichier (){
        this.dateCreation = LocalDate.now();
    }
    
    public Fichier (String nom){
       this.nom = nom;
    }
    
    public Fichier(String nom, Repertoire repertoireParent){
        this(nom);
        this.repertoireParent= repertoireParent;
        if (repertoireParent != null){
            this.repertoireParent.getFichier().add(this);
        }
        
    }
    
    public String getNom(){
        return this.nom;
    }
    
    public static Repertoire getRoot(){
        return root;
    }
    
    public abstract int getTaille();
    
    public String getNomComplet(){
        if (repertoireParent == null){
            return this.nom;
        }    
        return repertoireParent.getNomComplet() + "/" + this.nom;
    }
    
    public static void sauvegarder() throws Exception{
        FileOutputStream fichier = new FileOutputStream(Fichier.chemin);
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fichier);
        objectOutputStream.writeObject(root);
        objectOutputStream.flush();
                
    }
    
    public static void restaurer() throws Exception{
        try{
            FileInputStream fichier = new FileInputStream(Fichier.chemin);
            ObjectInputStream objectInputStream = new ObjectInputStream(fichier);
            root = (Repertoire) objectInputStream.readObject();
        }catch (FileNotFoundException e){
            
        }catch (IOException e){
            
        }catch (ClassNotFoundException e){
            
        } 
    }
    
    public Repertoire getReperetoireParent (){
        return this.repertoireParent;
    }
    
    public abstract boolean estRepertoire();
    
}
