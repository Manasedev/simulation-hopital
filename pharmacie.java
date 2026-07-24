import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.Vector;
public class pharmacie extends chambre{

    public pharmacie(int number, int xa, int ya, int za, int largeura, int hauteura, int elevationa, point one, point two){
        super(number, xa, ya, za, largeura, hauteura, elevationa, one, two);
    }
    @Override
    public void dessine(Graphics g, int stage){
        if (getZ()==stage) {
            g.setColor(Color.GREEN);
            g.drawRect(getXi(), getYi(), getLargeur(), getHauteur());
            g.fillRect(getXi(), getYi(), getLargeur(), getHauteur());
            g.setColor(Color.BLACK);
            g.drawRect(getXi()-getElevation(), getYi()-getElevation(), getLargeur(), getHauteur());
            g.drawLine(getXi(),getYi(),getXi()-getElevation(),getYi()-getElevation());
            g.drawLine(getXi(),getYi()+getHauteur(),getXi()-getElevation(),getYi()+getHauteur()-getElevation());
            g.drawLine(getXi()+getLargeur(),getYi(),getXi()+getLargeur()-getElevation(),getYi()-getElevation());
            g.drawLine(getXi()+getLargeur(),getYi()+getHauteur(),getXi()+getLargeur()-getElevation(),getYi()+getHauteur()-getElevation());
            // g.setColor(Color.BLUE);
            g.drawLine(getP1().getX()-getElevation()+2, getP1().getY()-getElevation()+2, getP2().getX()-getElevation()+2, getP2().getY()-getElevation()+2);
            g.drawLine(getP1().getX(), getP1().getY(), getP1().getX()-getElevation()+2, getP1().getY()-getElevation()+2);
            g.drawLine( getP2().getX()-getElevation()+2, getP2().getY()-getElevation()+2, getP2().getX(), getP2().getY());
            g.drawLine(getP1().getX(), getP1().getY(), getP2().getX(), getP2().getY());
            
        }
    }
}