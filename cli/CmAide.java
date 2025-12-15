/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.fichiers.cli;

/**
 *
 * @author DELL
 */
public class CmAide extends Commande {
    @Override
    public void executer() {
        System.out.println("Commande d'aide");
    }

    @Override
    public void setParametres(String[] parametres) {
    }
    
}
