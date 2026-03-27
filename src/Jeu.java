/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Youssouf kondeimi
 */
public class Jeu {
    // Attributs 
    private LesPersonnages lesPers; //collection des Personnages utilisés pour le Jeu 
    private LesJoueurs lesJ; // joueurs qui participent au jeu
    private PlateauJeu monP; // Le plateau du jeu 
    private Action act; // Action a réaliser (action accomplie par le joueur courant en fonction de ses cartes le cas échéant)
    private int indC; // Indice du joueur courant 
    
    //Accesseur 

    public LesPersonnages getPersonnages() {
        return this.lesPers;
    }

    public LesJoueurs getJoueurs() {
        return this.lesJ;
    }

    public PlateauJeu getPlateau() {
        return this.monP;
    }

    public Action getAct() {
        return this.act;
    }

    public int getIndC() {
        return this.indC;
    }
    
    // Constructeur 
    public Jeu (LesPersonnages lp, LesJoueurs lj, int nbc)
    {   // avec nbc correspond au niveau de jeu qui a été selestionné par les joueurs
        this.lesPers= lp;
        this.lesJ= lj;
        this.monP = new PlateauJeu(nbc);
        this.act= null;
        this.indC=0;
    }
    
    // Methodes
    
  //returne le joueur correspondant à l'indice qu'on a transmis
    public Joueur getJoueurCourant() 
    {
        return this.lesJ.getJoueur(indC);
    }
    
    // returne l'indice du joueur suivant
    public int getIndSuivant(int j)
    {
        return (j+1)%this.lesJ.getNbJoueurs();
    }// Quand on est au dernier joueur on revient au premier
    
    
    //returne le joueur suivant
    public Joueur getJoueurSuivant(int j)
    {return this.lesJ.getJoueur(getIndSuivant(j));}
    
    public void setJoueurCourant(int n)
    {
        this.indC=n;
    }
    
    public boolean finJeu()
    {
        return this.monP.jeuVide();
    } 
    //méthode qui retourne le nombre total de personnages des autres joueurs
    public int nbPers(){
     int n=0;
     for(int i=0;i<this.lesJ.getNbJoueurs();i++)
     {if(i!=this.indC)
          n+=this.lesJ.getJoueur(i).getPaquet().getTaille();
     }
     return n;
    }
    
    // Methode pour traiter le nombre de tour du jeu 
    public int traiterTour( Joueur jo, int s)
    {
        //initialisation bonus à -1
        int bonus=-1;
        //récuperation du personnage
        Personnage pers = this.lesPers.getPerso(s);
        //ajout du personnage au paquet du joueur
        jo.ajoutePersoPaquet(pers);
        //récuperer la famille
        String fp = pers.getFamille();
        //récuperer le nb total de perso de la famille 
        int npf = this.lesPers.getPersosFamille(fp).getTaille();
        //récuperer le nombre total de personnage de fp dans paquet
        int npj = jo.getPaquet().getPersosFamille(fp).getTaille();
        
        
        //comparaison de 2 valeurs
        if(npj == npf)
        {  //rend 0 si le joueur a gagné sa famille préféré et le jeu termine
          if(fp.equals(jo.getFamillePrefere()))  
          {
              bonus=0;
              this.monP.termineJeu();
          }
          else  // si c'est pas la famille préférée 
              
          {
               //existence de cartes chez les autres joueurs
              if(this.nbPers()>0)
              {
                  //tester quelle famille
                  if(fp.equals("rares") || fp.equals("communs"))
                      bonus=1;
                  else if(fp.equals("alpins-femmes") || fp.equals("as-des-pistes"))
                          bonus=3;
                       else
                           bonus=2;
              }
          }
          
        }
            
          
        
        return bonus;
    }
    
}
