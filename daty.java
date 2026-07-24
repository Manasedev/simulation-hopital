public class daty {

    private int jour;
    private int mois;
    private int annee;

    public daty(int j, int m, int a){
        this.mois=m;
        this.annee=a;
        this.jour=j;
    }

    public void set_date(int j, int m, int a){
        this.mois=m;
        this.annee=a;
        this.jour=j;
    }


    // public daty(int j, int m, int a){
        // if (m>12 || m<=0) {
            // System.out.println("Mois inexistant.");
        // }
        // else{
            // this.mois=m;
            // this.annee=a;
            // this.jour=j;
            // if (m==1 || m==3 || m==5 || m==7 || m==8 || m== 10 || m==12) {
                // if (j<=31) {
                    // this.jour=j;
                // }
            // }
            // else if (m==4 || m==6 || m==9 || m==11) {
                // if (j<=30) {
                    // this.jour=j;
                // }
            // }
            // else{
                // int q=this.annee/4;
                // int r=this.annee-q*4;
                // if (r!=0) {
                    // if(j<28){
                        // this.jour=j;
                    // }
                // }
                // else{
                    // int qu=this.annee/100;
                    // int re=this.annee-qu*100;
                    // if (re!=0) {
                        // if(j<29){
                            // this.jour=j;
                        // }
                    // }
                    // else{
                        // int quotient=this.annee/400;
                        // int reste=this.annee-quotient*400;
                        // if (reste==0) {
                            // if(j<29){
                                // this.jour=j;
                            // }
                        // }
                        // else{
                            // if(j<28){
                                // this.jour=j;
                            // }
                        // }
                    // }
                // }
            // }
        // }
    // }
    public int getAnnee() {
        return annee;
    }
    public int getJour() {
        return jour;
    }
    public int getMois() {
        return mois;
    }
    public void setAnnee(int annee) {
        this.annee = annee;
    }
    public void setJour(int jour) {
        this.jour = jour;
    }
    public void setMois(int mois) {
        this.mois = mois;
    }


    public boolean comparer(daty d){
        //raha recent kokoa i this dia false else true;
        if (d.annee>this.annee) {
            return true;
        }
        else if(d.annee<this.annee){
            return false;
        }
        else{
            if (d.mois>this.mois) {
                return true;
            }
            else if(d.mois<this.mois){
                return false;
            }
            else{
                if (d.jour>this.jour) {
                    return true;
                }
                else if (d.jour==this.jour) {
                    return false;
                }
                else {
                    return false;
                }
            }
        }
    }


    public daty ajout(int andro, int volana, int taona){
        int add=0;
        if (this.mois==1 || this.mois==3 || this.mois==5 || this.mois==7 || this.mois==8 || this.mois== 10 || this.mois==12) {
            add=31;
        }
        else if (this.mois==4 || this.mois==6 || this.mois==9 || this.mois==11) {
            add=30;
        }
        else{
            int qi=this.annee/4;
            int ri=this.annee-qi*4;
            if (ri!=0) {
                add=28;
            }
            else{
                int qu=this.annee/100;
                int re=this.annee-qu*100;
                if (re!=0) {
                    add=28;
                }
                else{
                    int quotient=this.annee/400;
                    int reste=this.annee-quotient*400;
                    if (reste==0) {
                        add=29;
                    }
                    else{
                        add=28;
                    }
                }
            }
        }

        int mijery_volana=this.mois;
        int mijery_taona=this.annee;
        this.jour=this.jour+andro;
        
        
        int q;
        int r;
        while (this.jour>add){
            this.jour=this.jour-add;
            this.mois=this.mois+1;
            mijery_volana=mijery_volana+1;
            if(mijery_volana>12){
                mijery_volana=1;
                mijery_taona=mijery_taona+1;//taona atombo;
            }
            if(add==31){
                if(mijery_volana==2){
                    q=mijery_taona/4;
                    r=mijery_taona-4*q;
                    if(r==0){
                        q=mijery_taona/100;
                        r=mijery_taona-q*100;
                        if(r==0){
                            q=mijery_taona/400;
                            r=mijery_taona-q*400;
                            if(r==0){
                                add=29;
                            }
                            else{
                                add=28;
                            }
                        }
                        else{
                            add=29;
                        }
                    }
                    else{
                        add=28;
                    }
                }
                else if(mijery_volana==8){
                    add=31;
                }
                else if(mijery_volana==1){
                    add=31;
                }
                else{
                    add=30;
                }
            }
            else{
                add=31;
            }
        }
        this.mois=this.mois+volana;
        while (this.mois>12){
            this.mois=this.mois-12;
            this.annee=this.annee+1;
        }
        this.annee=this.annee+taona;
        return this;
    }
}