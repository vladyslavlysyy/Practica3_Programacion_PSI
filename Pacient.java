

public class Pacient {
    private String Nom;
    private int Edat;
    private boolean Alergia;
    private int tipusPacient;

    private boolean PrimerFill;
    private boolean diabetis;

    private int MinutsdesdeInici;

    private String ZonaLessio;

    private float  GrauUrgencia;

    public Pacient(String nom, int edat, boolean alergia, int tipusPacient) {
        this.Nom = nom;
        this.Edat = edat;
        this.Alergia = alergia;
        this.tipusPacient = tipusPacient;
    }

    public void AssignarSalaPacient(Cardiologia cardiologia, Ginececologia ginececologia, Traumatologia traumatologia) {
        if (this.tipusPacient == 1) { // Ginecologia
            ginececologia.AfegirPacientGinecologia(this);
        } else if (this.tipusPacient == 2) { // Cardiologia
            cardiologia.AfegirPacientCardiologia(this);
        } else if (this.tipusPacient == 3) { // Traumatologia
            traumatologia.AfegirPacientTraumatologia(this);
        }
    }

    // Assignar GrauUrgencia
    public void AssignarGrauUrgencia() {
        this.GrauUrgencia = (float) this.Edat / 20;

        if (this.tipusPacient == 1) { // Ginecologia
            if (this.PrimerFill) {
                this.GrauUrgencia += 0.3;
            }
            if (this.diabetis) {
                this.GrauUrgencia += 0.5;
            }
        } 
        
        else if (this.tipusPacient == 2) { // Cardiologia
            int intervals = this.MinutsdesdeInici / 5;
            this.GrauUrgencia += intervals * 0.1;   
        }
    }

    public void AugmentarGrauUrgencia(float increment) {
        this.GrauUrgencia += increment;
    } 

    // Getters
    public float getGrauUrgencia() {
        return GrauUrgencia;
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
    public boolean getPrimerFill() {
        return PrimerFill;
    }
    public boolean getDiabetis() {
        return diabetis;
    }
    public int getMinutsdesdeInici() {
        return MinutsdesdeInici;
    }
    public String getZonaLessio() {
        return ZonaLessio;
    }



}
