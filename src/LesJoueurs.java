
import java.util.*;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Youssouf kondeimi
 */
public class LesJoueurs {
    
    // attriuts 
    private ArrayList<Joueur> lstJ;
    
    // constructeur 
           
    public LesJoueurs()
    {
        this.lstJ= new ArrayList<>();
    }
    
    //Methodes 
    
    public Joueur getJoueur(int i)  // qui retourne le joueur d’indice i, ou null
    {
        if(i>=0 && i< this.lstJ.size())
            return this.lstJ.get(i);
        else 
            return null;
    }
    
    //qui renvoie l’indice du joueur j, donné en paramètre (on pourra
    //utiliser la méthode « indexOf » de la classe ArrayList)
    public int getIndiceJoueur(Joueur j) 
    {
        return lstJ.indexOf(j);
    }
    //
    public int getNbJoueurs()  //qui retourne le nombre de joueurs de la liste.
    {
        return lstJ.size();
    }
    //
    public void ajouteJoueur(Joueur j)  //qui permet l’ajout du joueur donné en paramètre
    {
        lstJ.add(j);
    }
    //
    public  Joueur  rechJoueur(String  p) //qui retourne le joueur dont le pseudo est donné en paramètre, ou null s’il n’existe pas
    {
        Joueur j =  new Joueur();
        for(int i=0 ; i<lstJ.size(); i++)
        {
            if(this.getJoueur(i).getPseudo().equals(p))
            {
                j= this.getJoueur(i);
            }
        }
        return j; 
        
    }
    //
    public  void  supprimeJoueur(Joueur  j) // qui supprime le joueur dont le pseudo est égal à celui du joueur passé en paramètre
    {
        int i =0;
        boolean trouve = false; 
        while(i<lstJ.size() && !trouve)
        {
            if(getJoueur(i).getPseudo().equals(j.getPseudo()))
            {
                this.lstJ.remove(i);
                trouve = true;
            }
            else 
                i++;
        }
    }
    //
     public LesJoueurs getGagnants()
    {
        int max=getJoueur(0).getScore();
        for(int i=1; i<getNbJoueurs();i++)
            if (getJoueur(i).getScore()>max)
                max=this.getJoueur(i).getScore();
        LesJoueurs lst=new LesJoueurs();
        for(int i=0; i<getNbJoueurs();i++)
            if (getJoueur(i).getScore()==max)
                lst.ajouteJoueur(getJoueur(i));
        return lst;
        
    }
    
    public String toString(){
           String s="";
        for(int i=0;i<this.lstJ.size();i++)
             s=s+i+"- "+this.getJoueur(i).toString()+"\n";
        return s;
        
    }
    
   
}
