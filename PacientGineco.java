public class PacientGineco extends Pacientfixed {
    private boolean PrimerFill;
    private boolean diabetis;

    //El constructor ja assigna el grau d'urgencia
    public PacientGineco(String Nom, int Edat, boolean Alergia, int tipusPacient, boolean PrimerFill, boolean diabetis) {
        super(Nom, Edat, Alergia, tipusPacient);
        this.PrimerFill = PrimerFill;
        this.diabetis = diabetis;

        calcularGrauUrgencia();
    }

    //Calcula el grau de urgencia per a pacients de ginecologia
    @Override
    public void calcularGrauUrgencia() {
        float grau = (float) (super.getEdat() / 20.0);

        if (PrimerFill) grau += 0.3;
        if (diabetis) grau += 0.5;

        super.setGrauUrgencia(grau);
    }

    // Getters
    public boolean getPrimerFill() {
        return PrimerFill;
    }
    public boolean getDiabetis() {
        return diabetis;
    }

    //infoPacient
    @Override 
    public void MostrarInfo(){
        super.MostrarInfo();
        System.out.println("Primer fill: " + PrimerFill);
        System.out.println("Diabetis: " + diabetis);
    }
}
