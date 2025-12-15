/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestion.fichiers;

import gestion.fichiers.cli.Commande;
import gestion.fichiers.cli.ParseurCommande;
import gestion.fichiers.metier.Fichier;
import gestion.fichiers.metier.Navigateur;
import gestion.fichiers.metier.Repertoire;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class GestionFichiers {

    private static Scanner clavier = new Scanner(System.in);
    private static ParseurCommande parseur = new ParseurCommande();
    private static Navigateur naviguer = new Navigateur ();

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
//    Repertoire root = new Repertoire("/", null);
//    Navigateur.getInstance().setRepertoireCourant(root);
    try{
        Fichier.restaurer();
    }catch (Exception e){
        e.printStackTrace();
    }
    Navigateur.getInstance().setRepertoireCourant(Fichier.getRoot());
    while(true){
        String chemin = "marcelineux" + 
                Navigateur.getInstance().getRepertoireCourant().getNomComplet()+"$";
        System.out.print(chemin);
        String strCmde = clavier.nextLine();
        Commande commande = parseur.parser(strCmde);
        commande.executer();
    }
//    téléchargements.estRepertoire();
    
    

    /**
     * @param args the command line arguments
     */
   
//        System.out.println("Bonjour du con !");
//        while (true){
//            String StrCmde = clavier.nextLine();
//        Commande commande = parseur.parser(StrCmde);
//        commande.executer();
//        
//            
//        } 

//           Parcours lproGL= new Parcours (1,"lproGL");
//           lproGL.InscrireParcours(new Etudiant ("JOFFI","Kossi Abalo",LocalDate.now(),645293));
//           System.out.println("\nBonjour du con ");
//           System.out.println("\n Taper votre commamnde : ");
//           while (true){        
//               String strCmde = clavier.nextLine();
//               Commande commande = parseur.parser(strCmde);
//               commande.executer();      
//            }
     

    }
    
}
