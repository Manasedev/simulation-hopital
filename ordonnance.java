public class ordonnance {

    private patient tsaboina;
    private docteur donneur;
    private medicament[] ilaina;
    private int[] quantite;
    private daty date_de_traitement;
    public ordonnance(patient t, docteur d, medicament[] i, daty dat, int[] q){
        tsaboina=t;
        donneur=d;
        ilaina=i;
        date_de_traitement=dat;
        quantite=q;
    }
}