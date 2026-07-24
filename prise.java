public class prise {

    medicament noanina;
    daty nihinana;
    public prise(medicament n, daty ni){
        this.noanina=n;
        this.nihinana=ni;
    }
    public void setNihinana(daty nihinana) {
        this.nihinana = nihinana;
    }
    public void setNoanina(medicament noanina) {
        this.noanina = noanina;
    }
    public daty getNihinana() {
        return nihinana;
    }
    public medicament getNoanina() {
        return noanina;
    }
}