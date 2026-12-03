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

    //grauUrgencia
    public void calcularGrauUrgencia() {
        this.grauUrgencia = (float) this.Edat / 20;
    }

    public void augmentarGrauUrgencia(float increment) {
        this.grauUrgencia += increment;
    }


    // Getters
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
    

    // Setters
    public void setGrauUrgencia(float grauUrgencia) {
        this.grauUrgencia = grauUrgencia;
    }


    //infoPacient
    public void toStringPacient() {
        System.out.println("Nom: " + Nom);
        System.out.println("Edat: " + Edat);
        System.out.println("Alergia: " + Alergia);
        System.out.println("Tipus de pacient: " + tipusPacient);
        System.out.println("Grau d'urgència: " + grauUrgencia);
    }

    public void MostrarInfo() {
        toStringPacient(); //Printea la info general
    }

    public void guardarPacientFitxer(){
        //Ni idea
    }


}
