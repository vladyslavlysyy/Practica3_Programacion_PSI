public class PacientGineco extends Pacientfixed {
    private boolean PrimerFill;
    private boolean diabetis;


    public PacientGineco(String Nom, int Edat, boolean Alergia, int tipusPacient, boolean PrimerFill, boolean diabetis) {
        super(Nom, Edat, Alergia, tipusPacient);
        this.PrimerFill = PrimerFill;
        this.diabetis = diabetis;

        calcularGrauUrgencia();
    }

    @Override
    public void calcularGrauUrgencia() {
        float grau = (float) (super.getEdat() / 20.0);

        if (PrimerFill) grau += 0.3;
        if (diabetis) grau += 0.5;

        super.setGrauUrgencia(grau);
    }
}
