public class patient extends personne{
    private maladie[] actuel;
    private int[] niveau;
    private prise[] fanafody_noaniny;
    private ordonnance[] carnet;

    public patient(String typea, int xa, int ya, int za, daty dtn,maladie[] act, int[] niv, double v){
        super(typea,xa,ya,za,dtn, v);
        this.actuel=act;
        this.niveau=niv;
        for (int i = 0; i < niveau.length; i++) {
            if (niveau[i]<0) {
                actuel[i]=null;
            }
        }
    }
    public void setCarnet(ordonnance[] carnet) {
        this.carnet = carnet;
    }
    public ordonnance[] getCarnet() {
        return carnet;
    }



    public void setFanafody_noaniny(prise[] fanafody_noaniny) {
        this.fanafody_noaniny = fanafody_noaniny;
    }



    public maladie[] getActuel() {
        return actuel;
    }
    public int[] getNiveau() {
        return niveau;
    }
    
    public prise[] getFanafody_noaniny() {
        return fanafody_noaniny;
    }

    
    
    public prise[] etendre(prise[] adalana){
        int taille=adalana.length;
        prise[] boite=new prise[taille*2];
        for (int j = 0; j < adalana.length; j++) {
            boite[j]=adalana[j];

        }
        adalana=boite;
        return adalana;
    }
   
   
    public void avale(medicament medoc,daty zao){
        daty sauv= new daty(zao.getJour(),zao.getMois(),zao.getAnnee());
        zao=zao.ajout(medoc.getMarge().getJour(),medoc.getMarge().getMois(),medoc.getMarge().getAnnee());
        if (zao.comparer(medoc.getDate_de_perremption())) {

            for (int i = 0; i < this.fanafody_noaniny.length; i++) {
                if (this.fanafody_noaniny[i]==null) {
                    this.fanafody_noaniny[i]=new prise(medoc, sauv);
                    // this.fanafody_noaniny[i].setNoanina(medoc);
                    // this.fanafody_noaniny[i].setNihinana(sauv);
                    // System.out.println(sauv.getJour());
                    break;
                }
                if (i==this.fanafody_noaniny.length-1 && this.fanafody_noaniny[i]!=null) {
                    this.fanafody_noaniny=this.etendre(this.fanafody_noaniny);
                }
            }
            
        }
    }
    
    
    public void avaler(medicament[] fan,daty zao){
        daty sauv=new daty(zao.getJour(),zao.getMois(),zao.getAnnee());
        for (int i = 0; i < fan.length; i++) {
            this.avale(fan[i], zao);
            zao.set_date(sauv.getJour(), sauv.getMois(), sauv.getAnnee());
            // System.out.println(zao.getJour()+"/"+zao.getMois()+"/"+zao.getAnnee());
        }
    }

    public maladie[] getMaladies(){
        int count=0;
        for (int i = 0; i < this.niveau.length; i++) {
            if (this.niveau[i]>0) {
                count=count+1;
            }
        }
        maladie[] voa=new maladie[count];
        for (int i = 0; i < this.niveau.length-1; i++) {
            if (this.niveau[i]>0) {
                if(this.actuel[i]!=null){
                    voa[i]=this.actuel[i];
                }
            }
        }
        return voa;

    }
}