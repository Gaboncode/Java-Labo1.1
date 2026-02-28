/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labo1.pkg1;

import java.util.Random;

/**
 *
 * @author ladmin
 */
public class CompteBancaireMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        CompteBancaire nc1 = new CompteBancaire();
        CompteBancaire nc2 =new CompteBancaire("Guy",123456789);
        CompteBancaire nc3 =new CompteBancaire("edna", 500.75,123456788);
        
        nc1.afficherInfosCompte();
        nc2.afficherInfosCompte();
        nc3.afficherInfosCompte();
    }
           
}
class CompteBancaire {//1. créer une class CompteBancaire
    private String titulaire;  //2. de cette à la 3ième les variables de la classe
    private double solde;
    private int numCompte;
    
    //3. constructeur vide
    CompteBancaire()
    {
        titulaire = "";
        solde = 0;
        numCompte= 0;//numéro automatique
    }
    
    //3. constructeur with titulaire and account number
    CompteBancaire(String titulaire, int numCompte)
    {
        this.titulaire = titulaire;
        this.solde = 0;
        this.numCompte = numCompte;
    }
    
    //4. constructeur with titulaire and account number
    CompteBancaire(String titulaire, double solde, int numCompte)
    {
        this.titulaire = titulaire;
        this.solde = solde;
        this.numCompte = numCompte;
    }
    
    public String getTitulaire()
    {
        return this.titulaire;
    }
    
    void afficherInfosCompte()
    {
        System.out.println("\n Le titulaire du compte est : "+ titulaire);
        System.out.println("\n Le solde du compte est : "+solde );
        System.out.println("\n Le numéro de compte est : "+numCompte );
    }
}



