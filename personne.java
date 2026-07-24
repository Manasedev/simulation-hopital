import java.awt.Color;
import java.awt.Graphics;
import javax.swing.*;
import java.awt.event.*;
public class personne{
    private String type;
    private String nom;
    private daty date_de_naissance;
    private double vola;
    private int x,y,z;
    public personne(String typea, int xa, int ya, int za, daty dtn, double v){
        x=xa;
        y=ya;
        z=za;
        this.type=typea;
        date_de_naissance=dtn;
        vola=v;
    }
    
    public void setVola(double vola) {
        this.vola = vola;
    }
    public void setDate_de_naissance(daty date_de_naissance) {
        this.date_de_naissance = date_de_naissance;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }
    public void setZ(int z) {
        this.z = z;
    }
    
    public daty getDate_de_naissance() {
        return date_de_naissance;
    }
    public String getNom() {
        return nom;
    }
    public String getType() {
        return type;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getZ() {
        return z;
    }
    public double getVola() {
        return vola;
    }

    public void deplacer(int xa, int ya, int za, fenetre p){
        personne olona=this;
        
        
        Timer animateur=new Timer(10, new ActionListener(){
            int etape=0;
            int index=-1;
            int change;
            
            int milieu;
            @Override
            public void actionPerformed(ActionEvent e){
                change=1;
                if(za!=p.affiche.etage){
                    // System.out.println("etage hafa");
                    change=0;
                }
                if(change==0){
                    if(olona.x>630){
                        olona.x=olona.x-1;
                    }
                    else if(olona.x<630){
                        olona.x=olona.x+1;
                    }
                    if(olona.y>450){
                        olona.y=olona.y-1;
                    }
                    else if(olona.y<450){
                        olona.y=olona.y+1;
                    }
                    if(olona.x==630 && olona.y==450){
                        p.affiche.selectionner.setZ(za);
                        p.affiche.setEtage(za);
                        change=1;
                    }
                    p.affiche.repaint();

                    return;
                }
                if (etape==0) {
                    for(int i=0; i<p.affiche.all_room.length; i++){
                        if(p.affiche.all_room[i].contains(xa, ya, 30, 30)){
                                etape=1;
                                index=i;
                                break;                        
                        }           
                    }
                    if (etape==0) {
                        etape=2;
                    }
                }
                
                
                if(change==1){
                    
                    if(etape==1){
                        milieu=(p.affiche.all_room[index].getP1().getX()+p.affiche.all_room[index].getP2().getX())/2;
                        if(olona.x>milieu){
                            olona.x=olona.x-1;
                        }
                        else if(olona.x<milieu){
                            olona.x=olona.x+1;
                        }
                        milieu=(p.affiche.all_room[index].getP1().getY()+p.affiche.all_room[index].getP2().getY())/2;
                        if(olona.y>milieu){
                            olona.y=olona.y-1;
                        }
                        else if(olona.y<milieu){
                            olona.y=olona.y+1;
                        }
                    }
                    if(etape==1 && olona.x==(p.affiche.all_room[index].getP1().getX()+p.affiche.all_room[index].getP2().getX())/2 && olona.y==(p.affiche.all_room[index].getP1().getY()+p.affiche.all_room[index].getP2().getY())/2){
                        etape=2;
                    }
                    
                    if(etape==2){
                        if(olona.x>xa){
                            olona.x=olona.x-1;
                        }
                        else if(olona.x<xa){
                            olona.x=olona.x+1;
                        }
                        if(olona.y>ya){
                            olona.y=olona.y-1;
                        }
                        else if(olona.y<ya){
                            olona.y=olona.y+1;
                        }
                    }
                }
                p.affiche.repaint();

                if(olona.x==xa && olona.y==ya && etape==2){
                    ((Timer)e.getSource()).stop();
                }
            }
        });
        // olona.z=za;
        animateur.start();
        
    }




    public void deplacepra(int xa, int ya, int za, principal affiche){
        personne olona=this;
        
        
        Timer animateur=new Timer(10, new ActionListener(){
            int etape=0;
            int index=-1;
            int change;
            
            int milieu;
            @Override
            public void actionPerformed(ActionEvent e){
                change=1;
                if(za!=affiche.etage){
                    // System.out.println("etage hafa");
                    change=0;
                }
                if(change==0){
                    if(olona.x>630){
                        olona.x=olona.x-1;
                    }
                    else if(olona.x<630){
                        olona.x=olona.x+1;
                    }
                    if(olona.y>450){
                        olona.y=olona.y-1;
                    }
                    else if(olona.y<450){
                        olona.y=olona.y+1;
                    }
                    if(olona.x==630 && olona.y==450){
                        affiche.selectionner.setZ(za);
                        affiche.setEtage(za);
                        change=1;
                    }
                    affiche.repaint();

                    return;
                }
                if (etape==0) {
                    for(int i=0; i<affiche.all_room.length; i++){
                        if(affiche.all_room[i].contains(xa, ya, 30, 30)){
                                etape=1;
                                index=i;
                                break;                        
                        }           
                    }
                    if (etape==0) {
                        etape=2;
                    }
                }
                
                
                if(change==1){
                    
                    if(etape==1){
                        milieu=(affiche.all_room[index].getP1().getX()+affiche.all_room[index].getP2().getX())/2;
                        if(olona.x>milieu){
                            olona.x=olona.x-1;
                        }
                        else if(olona.x<milieu){
                            olona.x=olona.x+1;
                        }
                        milieu=(affiche.all_room[index].getP1().getY()+affiche.all_room[index].getP2().getY())/2;
                        if(olona.y>milieu){
                            olona.y=olona.y-1;
                        }
                        else if(olona.y<milieu){
                            olona.y=olona.y+1;
                        }
                    }
                    if(etape==1 && olona.x==(affiche.all_room[index].getP1().getX()+affiche.all_room[index].getP2().getX())/2 && olona.y==(affiche.all_room[index].getP1().getY()+affiche.all_room[index].getP2().getY())/2){
                        etape=2;
                    }
                    
                    if(etape==2){
                        if(olona.x>xa){
                            olona.x=olona.x-1;
                        }
                        else if(olona.x<xa){
                            olona.x=olona.x+1;
                        }
                        if(olona.y>ya){
                            olona.y=olona.y-1;
                        }
                        else if(olona.y<ya){
                            olona.y=olona.y+1;
                        }
                    }
                }
                affiche.repaint();

                if(olona.x==xa && olona.y==ya && etape==2){
                    ((Timer)e.getSource()).stop();
                }
            }
        });
        // olona.z=za;
        animateur.start();
        
    }







    public void dessine(Graphics g, int stage){
        if (z==stage) {
            if (type=="d") {
                g.setColor(Color.BLACK);
                g.drawOval(x, y, 30, 30);
                g.setColor(Color.WHITE);
            }
            else if(type=="v"){
                g.setColor(Color.GREEN);
            }
            else if (type=="p") {
                g.setColor(Color.RED);
            }
            else{
                g.setColor(Color.BLACK);
            }
            g.fillOval(x, y, 30, 30);
        }
    }

}