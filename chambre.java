import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.Vector;
public class chambre extends Rectangle{
    private int numero;
    private Vector personne;
    private int x,y,z,largeur,hauteur,elevation;
    private point p1,p2;
    public chambre(int number, int xa,int ya,int za, int largeura, int hauteura, int elevationa,point pone,point ptwo){
        // super(xa, ya, largeura, hauteura);
        x=xa;
        y=ya;
        z=za;
        largeur=largeura;
        hauteur=hauteura;
        elevation=elevationa;
        this.numero=number;
        p1=pone;
        p2=ptwo;
    }
    public int getLargeur(){
        return largeur;
    }
    public int getHauteur(){
        return hauteur;
    }
    public int getXi(){
        return x;
    }
    public int getYi(){
        return y;
    }
    public int getZ(){
        return z;
    }
    
    public int getElevation(){
        return elevation;
    }
    public Vector getPersonne() {
        return personne;
    }
    public point getP1(){
        return p1;
    }
    public point getP2(){
        return p2;
    }
    public void dessine(Graphics g, int stage){
        if (z==stage) {
            g.setColor(Color.BLUE);
            g.drawRect(x, y, largeur, hauteur);
            g.fillRect(x, y, largeur, hauteur);
            g.setColor(Color.BLACK);
            g.drawRect(x-elevation, y-elevation, largeur, hauteur);
            g.drawLine(x,y,x-elevation,y-elevation);
            g.drawLine(x,y+hauteur,x-elevation,y+hauteur-elevation);
            g.drawLine(x+largeur,y,x+largeur-elevation,y-elevation);
            g.drawLine(x+largeur,y+hauteur,x+largeur-elevation,y+hauteur-elevation);
            // g.setColor(Color.BLUE);
            g.drawLine(p1.getX()-elevation+10, p1.getY()-elevation+10, p2.getX()-elevation+10, p2.getY()-elevation+10);
            g.drawLine(p1.getX(), p1.getY(), p1.getX()-elevation+10, p1.getY()-elevation+10);
            g.drawLine( p2.getX()-elevation+10, p2.getY()-elevation+10, p2.getX(), p2.getY());
            g.drawLine(p1.getX(), p1.getY(), p2.getX(), p2.getY());
            
        }
    }

}