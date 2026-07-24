public class medicament {
    private String nom;
    private float prix;
    private maladie[] currable;
    private daty date_de_perremption;
    private daty marge;
    public medicament(String n, float p, maladie[] c, daty perrempt, daty mrge){
        this.nom=n;
        this.prix=p;
        this.currable=c;
        this.date_de_perremption.set_date(perrempt.getJour(),perrempt.getMois(), perrempt.getAnnee());
        this.marge.set_date(mrge.getJour(),mrge.getMois(), mrge.getAnnee());
    }

    public void setPrix(float prix) {
        this.prix = prix;
    }
    public void setCurrable(maladie[] currable) {
        this.currable = currable;
    }
    public void setDate_de_perremption(daty date_perremption) {
        this.date_de_perremption = date_perremption;
    }
    public void setMarge(daty marge) {
        this.marge = marge;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getNom() {
        return nom;
    }
    public float getPrix() {
        return prix;
    }
    public maladie[] getCurrable() {
        return currable;
    }
    public daty getDate_de_perremption() {
        return date_de_perremption;
    }
    public daty getMarge() {
        return marge;
    }

}