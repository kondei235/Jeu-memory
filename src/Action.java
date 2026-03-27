/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Youssouf kondeimi
 */
public abstract class Action {
    
    //Attributs 
    private Joueur j; // Joueur à l'origine de l'action
    private String descriptif; //Nature de 'action
    private String deroulement ;
    
    //Accesseur 

    public Joueur getJoueurCourant() {
        return this.j;
    }

    public void setJoueurCourant(Joueur j) {
        this.j = j;
    }

    public String getDescriptif() {
        return this.descriptif;
    }

    public void setDescriptif(String descriptif) {
        this.descriptif = descriptif;
    }

    public String getDeroulement() {
        return this.deroulement;
    }
    
    public void setDeroulement(String deroulement) {
        this.deroulement = deroulement;
    }
    
    // Constructeur 
    public Action(Joueur sc, String d)
    {
        this.j= sc;
        this.descriptif= d;
        this.deroulement="";
    }
     
    // Methode abstrait
    public abstract int execute();
    //toString
    public String toSring()
    {
    return "Action effectuée par "+this.j.getPseudo()+" : "+this.descriptif+"\n"+this.deroulement+"\n";
    }
             
}
