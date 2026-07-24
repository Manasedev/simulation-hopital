//asiana identifiant int , anarana(vita);
public class maladie {
    private String nom;
    private String[] mode_de_transmission;
    private int identifiant;
    private boolean mortel;
    private int dangerosite;
    public maladie(String n, int i){
        this.nom=n;
        this.identifiant=i;
    }
    public void set_maladie(String n,int i, String[] mdt, boolean m, int d){
    this.nom=n;
    this.mode_de_transmission=mdt;
    this.mortel=m;
    this.dangerosite=d;
    this.identifiant=i;
    }
    public void setDangerosite(int dangerosite) {
        this.dangerosite = dangerosite;
    }
    public void setMode_de_transmission(String[] mode_de_transmission) {
        this.mode_de_transmission = mode_de_transmission;
    }
    public void setMortel(boolean mortel) {
        this.mortel = mortel;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setIdentifiant(int identifiant) {
        this.identifiant = identifiant;
    }
    public String getNom() {
        return nom;
    }
    public int getIdentifiant() {
        return identifiant;
    }
    public String[] getMode_de_transmission() {
        return mode_de_transmission;
    }
    public int getDangerosite() {
        return dangerosite;
    }

}