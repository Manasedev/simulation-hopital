import java.awt.event.MouseEvent;

import javax.swing.*;

public class fenetre extends JFrame{
    int stage=0;
    JButton deplace=new JButton();
    JTextField abs=new JTextField();
    JTextField ord=new JTextField();
    JTextField k=new JTextField();
    JTextField etage=new JTextField();
    JButton changestage=new JButton();
    principal affiche=new principal(stage);
    public fenetre(){
        setTitle("Sauver les patients");
        setSize(1000, 1000);
        setLayout(null);
        deplace.setBounds(420, 620, 100, 50);
        abs.setBounds(90, 620, 100, 50);
        ord.setBounds(200, 620, 100, 50);
        k.setBounds(310, 620, 100, 50);
        etage.setBounds(710, 20, 100, 50);
        changestage.setBounds(710, 100, 100, 50);
        changestage.setText("Changestage");
        changestage.addMouseListener(new ecoute(this){
            @Override
            public void mouseClicked(MouseEvent e){
                try {
                    f.stage=Integer.parseInt(f.etage.getText());
                    f.affiche.setEtage(f.stage);
                } catch (Exception ef) {
                }
            }
        });
        deplace.setText("deplacer");
        deplace.addMouseListener(new ecoute(this){
            @Override
            public void mouseClicked(MouseEvent e){
                try{
                    f.affiche.selectionner.deplacer(Integer.parseInt(f.abs.getText()),Integer.parseInt(f.ord.getText()), Integer.parseInt(f.k.getText()), f);
                }
                catch(Exception ef){
                }
            }
        });
        
        affiche.setBounds(10, 100, 680, 500);
        // affiche.addMouseListener(new ecoutepannel(affiche));
        add(affiche);
        add(deplace);
        add(abs);
        add(ord);
        add(k);
        add(changestage);
        add(etage);
        
        setVisible(true);
    }
    
}