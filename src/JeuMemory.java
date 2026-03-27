
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import static java.lang.Integer.parseInt;


/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Youssouf kondeimi
 */
public class JeuMemory extends javax.swing.JFrame {

    /**
     * Creates new form JeuMemory
     */
    // Attributs
    private LesPersonnages persos ; // Attributs les personnages pour gerer les personnages du jeu
    private LesJoueurs joueurs ;  // Pour gerer les joueurs du jeu
    private Jeu jeu; // pour la gestion d’un tour de jeu
    private int l1, c1, l2, c2; // pour les cartes sélectionnées à chaque tour de jeu
    private  int p1 ,p2; //les positions des cartes sélectionnées à chaque tour de jeu.
    private PlateauJeu plateau; //plateau qui sera récuperé à partir du jeu lors de son initialisation
    
    // CONSTRUCTEUR
    public JeuMemory() {
        initComponents();
        this.joueurs= new LesJoueurs(); // Allocation memoire pour stocker de joueur
        this.persos = new LesPersonnages(4); // Allocation memoire pour stocker les personnages
        //initialisation de coordonnées de cases en -1
        this.l1= -1;this.c1= -1;
        this.l2= -1;this.c2= -1;
        this.p1=-1;
        this.p2=-1;
        this.jeu=new Jeu(this.persos,this.joueurs,4);
        this.plateau=this.jeu.getPlateau();//f
    }
    
    // Méthode exécute après le clic sur une carte du jeu 
    private void boutonActionPerformed(ActionEvent evt) 
    {
        //recuperer le bouton 
        JButton bt = (JButton)evt.getSource();//bouton recupéré
        int pos=0; //initialisation de la position à 0
        int num = Integer.parseInt(bt.getName());//recupéré le numéro du bouton
        int l = 0; //pour recuperer la ligne 
        int c= 0;   //pour recuperer la colonne 
        
        int ligne = this.plateau.getNblig(); // nombre de ligne du plateau
        int colonne = this.plateau.getNbcol();  // nombre de colnne du plateau 
        int n = -1;  // valeur qui va être incrementer 
        
        // Parcours le plateau de jeu pour trouver la carte correspondante
        for(int i=0 ; i<ligne ; i++)
        {
            for(int j=0; j<colonne ; j++)
            {
                n++;
                // Vérifier si le numéro trouvé correspond à celui du bouton cliqué
                if(n==num)  // compare la valeur incrementée celle du bouton
                {
                    pos=n; // Enregistrer la position de la carte correspondante
                    l=i;
                    c=j;
                }
            }       
        }
        // recuperé la valeur associée à la carte 
        int valeur = this.plateau.getCase(l, c);
        
        Image img = this.persos.getPerso(valeur).getPhoto().getScaledInstance(bt.getWidth(),bt.getHeight(),Image.SCALE_SMOOTH);
        bt.setIcon(new ImageIcon(img));
         
        // Si c'est la premiere carte qui est tournée
        if(this.l1==-1 && this.c1==-1)
        {
            //on fait l1=l et c1=c
            this.l1=l;
            this.c1=c;
            this.p1=pos;
        }    
        //sinon si c est la deuxieme carte qui est tourne 
        else if(l2==-1 && c2==-1)
        {
           // on fait l2=l et c2=c
            this.l2=l;
            this.c2=c;
            
            if(l2!=l1 || c2!=c1)
            {
            this.p2=pos;
            
           // on appelle la methode startTimer() 
            startTimer();
            }
            else 
            {this.l2=-1; this.c2=-1;}
        }
    }
    
    
    
    //Methode qui permet d'avoir un temps d'attente apres le clic sur la deuxieme carte   
    public void startTimer(){
        // définit un timer qui lance la vérification des deux personnages au bout d'une demi-seconde
        Timer t = new Timer(500, new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                verifPersos();
            }
        });
        t.setRepeats(false);
        t.start();
    }
    
    //Methode qui verifie les deux cartes retounes 
    public void verifPersos() 
    {    
        int c=this.plateau.getNbcol();
        int val1 = this.jeu.getPlateau().getCase(l1, c1);
        int val2 = this.jeu.getPlateau().getCase(l2, c2);
        JButton b1= (JButton)Panneau.getComponent(this.p1);
        JButton b2= (JButton)Panneau.getComponent(this.p2);
        if(val1==val2)
        {   
            b1.setEnabled(false);
            b2.setEnabled(false);
            //recuperé la famille
            String fam = this.persos.getPerso(val1).getFamille();
            //  appel à traiterTour(...)
            int bonus = this.jeu.traiterTour(this.jeu.getJoueurCourant(), val1);
            //tester bonus
            if(bonus>=0)
            {
                Edition.append("\n\nBravo! \n"+this.jeu.getJoueurCourant().getPseudo()+" a récupérer tous les personnages de la famille "+fam);
                 traitementBonus(bonus);
                        //bonus=-1;
                      //changer de joueur
                int indC  =this.jeu.getIndC();
                this.jeu.setJoueurCourant(this.jeu.getIndSuivant(indC));
                Jcourant.setText("c'est à "+this.jeu.getJoueurCourant().getPseudo()+" de joueur!");
                
            }
            // Les cartes sont retires du plateau
            this.plateau.invalide(l1, c1, l2, c2);
            //S'il n y a plus de carte a retouner
            if(this.plateau.jeuVide())
            { 
                Edition.append("\n  FIN DE JEU");
                LesJoueurs lesj = this.jeu.getJoueurs().getGagnants();
                if(lesj.getNbJoueurs()>1)
                {Edition.append("\nLes joueurs gagnants sont:\n"+lesj.toString());
                 
                }
                else if(lesj.getNbJoueurs()==1)
                {Edition.append("\nLe joueur gagnant est: "+lesj.getJoueur(0).toString());
                 Jcourant.setText("C'est "+lesj.getJoueur(0).getPseudo()+" le gagnant");
                }
            }
            else
                Edition.append("\nTour avec  "+this.jeu.getJoueurCourant());
               NbpersosT.setText("Nombre de personnages trouvés: "+(this.persos.getTaille()-this.plateau.getNbp()));
                NbpersosR.setText("Nombre de personnages restant: "+this.plateau.getNbp());
           
        }
        else 
        {
         
            b1.setIcon(null);
            b2.setIcon(null);
            
            int indc = this.jeu.getIndC();
            this.jeu.setJoueurCourant(this.jeu.getIndSuivant(indc));
            Jcourant.setText("C'est à "+this.jeu.getJoueurCourant().getPseudo()+" de jouer");
          
        }
        this.l1=-1;this.c1=-1;this.l2=-1;this.c2=-1; 
    }
    
    private void traitementBonus(int b){
        
    
           if(b==0)
                {
                    this.jeu.finJeu();
                    Edition.append("\nC'est sa famille préferée \n");
                    Edition.append(this.jeu.getJoueurCourant().getPseudo()+" a gagné ! \n");
                    // Tous les boutons sont bloques
                    int nbc=this.plateau.getNbc();
                    for(int i=0 ; i<nbc; i++)    // ou i< this.persos.getTaille()*2 
                        // rendre inactive le bouton
                    { JButton bt=(JButton)Panneau.getComponent(i);
                            bt.setEnabled(false);}
                }//Fin bonnus==0
                else if(b==1)//cas de tranfert
                {
                    TransfertDlg transfert = new TransfertDlg(this,true,this.joueurs,this.jeu.getIndC());
                    transfert.setVisible(true);
                    if(transfert.isOk()==true)// un tranfert a eu lieu
                        //afficher le resultat du transfert
                        Edition.append("\n"+transfert.getTransfert().getDeroulement());
                }
                else if(b==2)
                {
                    BatailleDlg bataille = new BatailleDlg(this,true,this.joueurs,this.jeu.getIndC());
                    bataille.setVisible(true);
                    if(bataille.isOk()==true)
                        Edition.append(bataille.getBataille().toString());
                    else
                        Edition.append("\n"+bataille.getBataille().getDeroulement());
                    
                }
  
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PInfos = new javax.swing.JPanel();
        PHaut = new javax.swing.JPanel();
        NbpersosT = new javax.swing.JLabel();
        NbpersosR = new javax.swing.JLabel();
        Jcourant = new javax.swing.JLabel();
        PBas = new javax.swing.JPanel();
        BDemarrer = new javax.swing.JButton();
        BRecommencer = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Edition = new javax.swing.JTextArea();
        Panneau = new javax.swing.JPanel();
        jMenuBar1 = new javax.swing.JMenuBar();
        MParametres = new javax.swing.JMenu();
        Options = new javax.swing.JMenuItem();
        AjoutJoueur = new javax.swing.JMenuItem();
        MVisualiser = new javax.swing.JMenu();
        MJoueur = new javax.swing.JMenuItem();
        MCarte = new javax.swing.JMenuItem();
        Test = new javax.swing.JMenu();
        Transfert_Test = new javax.swing.JMenuItem();
        Bataille_Test = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PInfos.setLayout(new java.awt.BorderLayout());

        PHaut.setLayout(new java.awt.GridLayout(3, 1));
        PHaut.add(NbpersosT);
        PHaut.add(NbpersosR);

        Jcourant.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        PHaut.add(Jcourant);

        PInfos.add(PHaut, java.awt.BorderLayout.NORTH);

        PBas.setLayout(new java.awt.GridLayout(1, 2));

        BDemarrer.setText("Démarrer");
        BDemarrer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BDemarrerMouseClicked(evt);
            }
        });
        BDemarrer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BDemarrerActionPerformed(evt);
            }
        });
        PBas.add(BDemarrer);

        BRecommencer.setText("Recommencer");
        BRecommencer.setEnabled(false);
        BRecommencer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BRecommencerActionPerformed(evt);
            }
        });
        PBas.add(BRecommencer);

        PInfos.add(PBas, java.awt.BorderLayout.SOUTH);

        Edition.setEditable(false);
        Edition.setColumns(20);
        Edition.setLineWrap(true);
        Edition.setRows(5);
        jScrollPane1.setViewportView(Edition);

        PInfos.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        getContentPane().add(PInfos, java.awt.BorderLayout.WEST);

        Panneau.setLayout(new java.awt.GridLayout(1, 0));
        getContentPane().add(Panneau, java.awt.BorderLayout.CENTER);

        MParametres.setText("Paramètres");

        Options.setText("Options");
        Options.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OptionsActionPerformed(evt);
            }
        });
        MParametres.add(Options);

        AjoutJoueur.setText("AjoutJoueur");
        AjoutJoueur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AjoutJoueurActionPerformed(evt);
            }
        });
        MParametres.add(AjoutJoueur);

        jMenuBar1.add(MParametres);

        MVisualiser.setText("Visualisation");

        MJoueur.setText("Joueurs");
        MJoueur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MJoueurActionPerformed(evt);
            }
        });
        MVisualiser.add(MJoueur);

        MCarte.setText("Cartes");
        MCarte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MCarteActionPerformed(evt);
            }
        });
        MVisualiser.add(MCarte);

        jMenuBar1.add(MVisualiser);

        Test.setText("Test");

        Transfert_Test.setText("Transfert_Test");
        Transfert_Test.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Transfert_TestActionPerformed(evt);
            }
        });
        Test.add(Transfert_Test);

        Bataille_Test.setText("Bataille_Test");
        Bataille_Test.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Bataille_TestActionPerformed(evt);
            }
        });
        Test.add(Bataille_Test);

        jMenuBar1.add(Test);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void OptionsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OptionsActionPerformed
        // TODO add your handling code here:
    // Creation d'une instance de InitDlg
        InitDlg diag = new InitDlg(this,true);
        diag.setSize(1000,800);
        diag.setVisible(true); // permet l'ouverture de cette derniere
        if(diag.getOk()==true) 
        {
            // boite fermée par valider
            // on recupere les jouers choisi 
            LesJoueurs lj=diag.getJoueurs(); // Recuperer les joueurs selectionnes
            for(int i=0; i<lj.getNbJoueurs();i++)
            {
              this.joueurs.ajouteJoueur(lj.getJoueur(i));
            }
            // on recupere le niveau 
            int niveau = diag.getNiveau(); // Recuperer le niveau choisi
            
            this.persos= new LesPersonnages(niveau);
            this.jeu = new Jeu(this.persos , this.joueurs , this.persos.getTaille());
            this.plateau=this.jeu.getPlateau();
            Options.setEnabled(false);
        }
    }//GEN-LAST:event_OptionsActionPerformed

    private void MJoueurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MJoueurActionPerformed
        // TODO add your handling code here:
         // Creation d'une instance de VisuJoueursDlg avec en parametre l'attributs de type
        // LesJouurs qui regroupe l'ensemble des joueurs du jeu
        VisuJoueursDlg diag = new VisuJoueursDlg(this,true,this.joueurs);
        diag.setSize(1000,400);
        diag.setVisible(true); // permet l'ouverture de cette derniere
    }//GEN-LAST:event_MJoueurActionPerformed

    private void AjoutJoueurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AjoutJoueurActionPerformed
        // TODO add your handling code here:
        // Creation d'unee instance de SaisieJoueurDlg avec en parametre 
        SaisieJoueurDlg diag = new SaisieJoueurDlg(this,true,this.persos);
        diag.setSize(600,400);
        diag.setVisible(true);
        if(diag.isOk()==true)
        {
           this.joueurs.ajouteJoueur(diag.getJoueur()); 
           Edition.append("Le joueur "+diag.getJoueur().getPseudo()+" a été ajouté au jeu");
        }
        
         
    }//GEN-LAST:event_AjoutJoueurActionPerformed

    private void MCarteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MCarteActionPerformed
        // TODO add your handling code here:

        VisuPersonnagesDlg diag = new VisuPersonnagesDlg(this,true,this.jeu.getJoueurCourant());
        diag.setVisible(true);
    }//GEN-LAST:event_MCarteActionPerformed

    private void Transfert_TestActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Transfert_TestActionPerformed
        // TODO add your handling code here:
        Joueur j1=new Joueur("FanMemory0", "commun");
        j1.initPaquetTest();
        Joueur j2=new Joueur("FanMemory1", "commun");
        LesJoueurs a= new LesJoueurs();
        j2.getPaquet().ajoutePerso(new Personnage("epiques", "burnout", 20));
        j2.getPaquet().ajoutePerso(new Personnage("epiques", "funk-ops", 30));
        j2.getPaquet().ajoutePerso(new Personnage("alpins-femmes", "mogul-master", 10));
        a.ajouteJoueur(j1);
        a.ajouteJoueur(j2);
        TransfertDlg diag = new TransfertDlg(this,true,a,0 );
        diag.setVisible(true);
        
    }//GEN-LAST:event_Transfert_TestActionPerformed

    private void BDemarrerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BDemarrerActionPerformed
        // TODO add your handling code here:
        if(joueurs.getNbJoueurs()>=2){
            Panneau.setVisible(true);
            Edition.append("\n"+this.joueurs.toString());
            BDemarrer.setEnabled(false);
            BRecommencer.setEnabled(true);
            Options.setEnabled(false);
            AjoutJoueur.setEnabled(false);
            MJoueur.setEnabled(true);
            MCarte.setEnabled(true);
            NbpersosT.setText("Nombre de personnages trouvés :"+(this.plateau.getNbc()-this.plateau.getNbp()));
            NbpersosR.setText("Nombre de personnages restant :"+this.persos.getTaille());
            Jcourant.setText("C'est à "+this.jeu.getJoueurCourant().getPseudo()+" de jouer");
            // construction dynamique de Panneau:Creation des grille du plateau de jeu pour les cartes 
            int l = this.jeu.getPlateau().getNblig();  // nombre deligne
            int c = this.jeu.getPlateau().getNbcol();   // nombre de colonne
            Panneau.setLayout(new GridLayout(l,c));
            // Boucle pour la creation des boutons de la grille
            for (int i=0 ; i<l*c ; i++) //ou this.persos.getTaille()*2
            {
                JButton bt = new JButton();
                bt.setName(""+i);
             
                bt.addActionListener(new ActionListener(){
                  public void actionPerformed(ActionEvent evt){
                    boutonActionPerformed(evt);
                }
                });
                Panneau.add(bt);
            }
        }
    
        else
        {  Edition.append("\nErreur! Sélectionnez au moins 2 joueurs");}
            
            
            
            
        
    }//GEN-LAST:event_BDemarrerActionPerformed

    private void BDemarrerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BDemarrerMouseClicked
        // TODO add your handling code here:
         
           
    }//GEN-LAST:event_BDemarrerMouseClicked

    private void BRecommencerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BRecommencerActionPerformed
        // TODO add your handling code here:
        
        this.Panneau.removeAll();
        Panneau.repaint();
        Panneau.setVisible(false);
        this.persos=new LesPersonnages();
        this.joueurs = new LesJoueurs();
        this.jeu = null;
        this.AjoutJoueur.setEnabled(true);
        this.BDemarrer.setEnabled(true);
        this.Options.setEnabled(true);
        NbpersosT.setText("");
        NbpersosR.setText("");
        Jcourant.setText("");
        Edition.setText("");
        
    }//GEN-LAST:event_BRecommencerActionPerformed

    private void Bataille_TestActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Bataille_TestActionPerformed
        // TODO add your handling code here:
         //ajout de cartes aux 2 premiers joueurs
         //this.joueurs.getJoueur(0).initPaquetTest();
         //this.joueurs.getJoueur(1).getPaquet().ajoutePerso(new Personnage("epiques", "burnout", 20));
         //this.joueurs.getJoueur(1).getPaquet().ajoutePerso(new Personnage("epiques", "funk-ops", 30));
         // ouverture de la boîte de dialogue, avec le 1er joueur en joueur courant.
         Joueur j1=new Joueur("FanMemory1", "commun");
         j1.getPaquet().ajoutePerso(new Personnage("communs", "assault-trooper", 10));
         j1.getPaquet().ajoutePerso(new Personnage("communs", "commando", 20));
         j1.getPaquet().ajoutePerso(new Personnage("rares", "absolute-zero", 10));
         Joueur j2=new Joueur("FanMemory2", "commun");
         j2.getPaquet().ajoutePerso(new Personnage("epiques", "burnout", 20));
         j2.getPaquet().ajoutePerso(new Personnage("epiques", "funk-ops", 30));
         j2.getPaquet().ajoutePerso(new Personnage("alpins-femmes", "mogul-master", 10));
         LesJoueurs lj= new LesJoueurs();
         lj.ajouteJoueur(j1);
         lj.ajouteJoueur(j2);
         BatailleDlg diag = new BatailleDlg(this, true, lj,0);
        //BatailleDlg diag = new BatailleDlg(this, true, this.joueurs, 0);
        diag.setSize(1000,600);
        diag.setVisible(true);
    }//GEN-LAST:event_Bataille_TestActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(JeuMemory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(JeuMemory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(JeuMemory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JeuMemory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
               JeuMemory Boite = new JeuMemory();
               Boite.setVisible(true);
               Boite.setSize(700, 400);
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem AjoutJoueur;
    private javax.swing.JButton BDemarrer;
    private javax.swing.JButton BRecommencer;
    private javax.swing.JMenuItem Bataille_Test;
    private javax.swing.JTextArea Edition;
    private javax.swing.JLabel Jcourant;
    private javax.swing.JMenuItem MCarte;
    private javax.swing.JMenuItem MJoueur;
    private javax.swing.JMenu MParametres;
    private javax.swing.JMenu MVisualiser;
    private javax.swing.JLabel NbpersosR;
    private javax.swing.JLabel NbpersosT;
    private javax.swing.JMenuItem Options;
    private javax.swing.JPanel PBas;
    private javax.swing.JPanel PHaut;
    private javax.swing.JPanel PInfos;
    private javax.swing.JPanel Panneau;
    private javax.swing.JMenu Test;
    private javax.swing.JMenuItem Transfert_Test;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
