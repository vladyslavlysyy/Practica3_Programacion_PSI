public abstract class Pacientfixed {
    private String Nom;
    private int Edat;
    private boolean Alergia;
    private int tipusPacient;

    private float grauUrgencia;

    public Pacientfixed(String Nom, int Edat, boolean Alergia, int tipusPacient) {
        this.Nom = Nom;
        this.Edat = Edat;
        this.Alergia = Alergia;
        this.tipusPacient = tipusPacient;
    }

    public void calcularGrauUrgencia() {
        this.grauUrgencia = (float) this.Edat / 20;
    }

    public float getGrauUrgencia() {
        return grauUrgencia;
    }
    public String getNom() {
        return Nom;
    }
    public int getEdat() {
        return Edat;
    }
    public boolean getAlergia() {
        return Alergia;
    }
    public int getTipusPacient() {
        return tipusPacient;
    }

    public void setGrauUrgencia(float grauUrgencia) {
        this.grauUrgencia = grauUrgencia;
    }

}
