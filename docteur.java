import java.util.Calendar;
public class docteur extends personne{
    private maladie[] specialite;
    
    public docteur(String typea, int xa, int ya, int za, daty dtn,double v){
        super(typea,xa,ya,za,dtn,v);
    }
    public void setSpecialite(maladie[] sp) {
        this.specialite=sp;
    }
    public maladie[] getSpecialite() {
        return specialite;
    }

    public void traiterPatient(patient marary){
        for (int i = 0; i < marary.getActuel().length; i++) {
            for (int j = 0; j < specialite.length; j++) {
                if (marary.getActuel()[i]!=null){
                    if(marary.getActuel()[i].getIdentifiant()==this.specialite[j].getIdentifiant()){
                        marary.getNiveau()[i]=marary.getNiveau()[i]-1;
                        if (marary.getNiveau()[i]<=0) {
                            marary.getNiveau()[i]=0;
                            marary.getActuel()[i]=null;
                        }
                        break;
                    }
                }
            }
        }
    }
    public ordonnance donner_ordonnance(patient marary, medicament[] rehetra){
        int isa=0;
        for (int i = 0; i < marary.getActuel().length; i++) {
            for (int j = 0; j < rehetra.length; j++) {
                for (int j2 = 0; j2 < rehetra[j].getCurrable().length; j2++) {
                    if (marary.getActuel()[i]!=null && marary.getActuel()[i].getIdentifiant()==rehetra[j].getCurrable()[j2].getIdentifiant()){
                        isa=isa+1;
                        j2=rehetra[j].getCurrable().length;
                    }
                }
            }
        }
        medicament[] liste=new medicament[isa];
        int[] quantite=new int[isa];
        for (int i = 0; i < marary.getActuel().length; i++) {
            for (int j = 0; j < rehetra.length; j++) {
                for (int j2 = 0; j2 < rehetra[j].getCurrable().length; j2++) {
                    if (marary.getActuel()[i]!=null && marary.getActuel()[i].getIdentifiant()==rehetra[j].getCurrable()[j2].getIdentifiant()){
                        liste[i]=rehetra[j];
                        quantite[i]=marary.getNiveau()[i];
                        j=rehetra.length;
                    }
                }
            }
        }
        Calendar androany=Calendar.getInstance();
        daty zao=new daty(androany.get(Calendar.DAY_OF_MONTH), androany.get(Calendar.MONTH)+1, androany.get(Calendar.YEAR));
        ordonnance taratasy=new ordonnance(marary, this, liste, zao, quantite);

        return taratasy;
    }
}