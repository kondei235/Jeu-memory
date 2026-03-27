/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Youssouf kondeimi
 */
public class Transfert extends Action {
    
    private Joueur cible;  //adversaire
    private String fp; //famille de la carte sélectionnée
    private LesPersonnages cartesTransferees; // cartes récuperées
    
    public LesPersonnages getCartesTransferees() {
        return this.cartesTransferees;
    }
    public Joueur getJoueurCible(){ return this.cible; }
    

    public Transfert(Joueur jc, Joueur c, String f) {
        super(jc, "Transfert de cartes");
        this.cible = c;
        this.fp=f;
        this.cartesTransferees= new LesPersonnages();
    }
    
    // Methode execute
    @Override
    public int execute() 
    {
        // Veification si la famille n'est pas nulle
        if(this.fp!=null)
        {
            // on retire les cartes du paquet du joueur cible
            this.cartesTransferees= this.cible.getPaquet().retirePersosFamille(this.fp);
            // On a joute les cartes dans le paquet du joueur courant en parcourant la liste de ces cartes recuperees
            for (int i=0; i<this.cartesTransferees.getTaille(); i++) 
            {
                this.getJoueurCourant().ajoutePersoPaquet(this.cartesTransferees.getPerso(i));
            }
            this.setDeroulement(this.getJoueurCourant().getPseudo()+" a pris les personnages de la famille "+this.fp+" à "+this.cible.getPseudo());
        } 
        return  this.cartesTransferees.getTaille();
    }
    
}
