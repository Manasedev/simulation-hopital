import java.awt.*;
import java.awt.event.*;
import java.util.Vector;

import javax.swing.*;
public class principal extends JPanel{
    // Vector all_personne;
    int etage;
    int count_doctor;
    int count_patient;
    int count_visiteur;
    docteur mpitsabo;
    visiteur mpividy;
    personne selectionner;
    chambre[] all_room=new chambre[3];
    personne[] all_personne=new personne[3];
    point pc10=new point(210, 80);
    point pc11=new point(210, 130);
    point pc20=new point(220,320);
    point pc21=new point(220,380);
    point pc30=new point(450,60);
    point pc31=new point(490,60);

    chambre c1=new chambre(1, 10, 60, 0, 200, 200, 10,pc10,pc11);
    pharmacie c2=new pharmacie(2, 220, 290, 0, 200, 200, 20,pc20,pc21);
    chambre c3=new chambre(2, 440, 60, 0, 200, 200, 30,pc30,pc31);

    daty natrhn=new daty(14, 12, 2008);
    personne p1=new personne("p", 100, 200, 0,natrhn,1000);
    docteur p2=new docteur("d", 200, 200, 0,natrhn,1000);
    visiteur p3=new visiteur("v", 100, 100, 0,natrhn,1000);


    public principal(int st){
        etage=st;
        // add(MouseListener(new ecoute(this)));
    }
    public void setEtage(int etage) {
        this.etage = etage;
        repaint();
    }
    public int getEtage(){
        return etage;
    }
    public void select_qlqn(MouseEvent e,int etage,Graphics g){
        for (int i = 0; i < all_personne.length; i++) {
            if (all_personne[i].getZ()==etage) {
                if (all_personne[i].getX()<=e.getX() && all_personne[i].getX()+30>=e.getX()) {
                    if (all_personne[i].getY()<=e.getY() && all_personne[i].getY()+30>=e.getY()) {
                        selectionner = all_personne[i];
                        // System.out.println(selectionner.getX());
                        repaint();
                    }                    
                }
            }
        }
    }
    @Override
    protected void paintComponent(Graphics g){
        // int etage=5;
        super.paintComponent(g);
        

        
        all_room[0]=c1;
        all_room[1]=c2;
        all_room[2]=c3;
        
        all_personne[0]=p1;
        all_personne[1]=p2;
        all_personne[2]=p3;

        for (int i = 0; i < all_room.length; i++) {
            all_room[i].dessine(g, etage);
            // for(int k=0; k<all_personne.length; k++){
            //     if(all_room[i].contains(all_personne[k].getX(),all_personne[k].getY(),30,30)){
            //         all_room[i].getPersonne().addElement(all_personne[k]);
            //     }
            //     if(all_personne[i].getType()=="p"){
            //         count_patient++;
            //     }
            //     if(all_personne[i].getType()=="d"){
            //         mpitsabo=p2;
            //         count_doctor++;
            //     }
            //     if(all_personne[i].getType()=="v"){
            //         count_visiteur++;
            //         mpividy=p3;
            //     }
            //     if(count_doctor>0 && count_patient>0){
            //         for(int n=0; n<all_room[k].getPersonne().size(); n++){
            //             if(all_room[i].getPersonne()[k].getType()=="p" && all_room[i].getPersonne()[k].getCarnet()[0]!=mpitsabo.donner_ordonnance((personne) all_room[i].getPersonne().get(k))){
            //                 all_room[i].getPersonne()[k].getCarnet()[0]=mpitsabo.donner_ordonnance(all_room[i].getPersonne()[k]);
            //             }
            //             if(all_room[i].getPersonne()[k].getCarnet()[0]!=null && count_visiteur>0){
            //                 for(int m=0; m<all_room.length; m++){
            //                     if(all_room[m] instanceof pharmacie){
            //                         mpividy.deplacepra(all_room[m].getXi(), all_room[m].getYi(), all_room[m].getLargeur(), all_room.getHauteur(), this);
            //                     }
            //                 }
            //             }
            //         }
            //     }
            // }
        }
        for (int j = 0; j < all_personne.length; j++) {

            all_personne[j].dessine(g, etage);
            if(all_personne[j]==selectionner && all_personne[j].getZ()==etage){
                g.setColor(Color.BLUE);
                g.drawOval(all_personne[j].getX()-1,all_personne[j].getY()-1,32,32);
            }
        }
        g.setColor(Color.BLACK);
        g.drawRect(0, 0, 678, 498);
        g.setColor(Color.BLACK);
        g.drawRect(620,440,50,50);
        addMouseListener(new ecoutepannel(this){
            @Override
            public void mouseClicked(MouseEvent e){
                select_qlqn(e, etage, g);
            }
        });
        setVisible(true);
    }

}