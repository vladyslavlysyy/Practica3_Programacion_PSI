

public class PacientCardio extends Pacientfixed {
    private int MinutsdesdeInici;

    public PacientCardio(String Nom, int Edat, boolean Alergia, int tipusPacient, int MinutsdesdeInici) {
        super(Nom, Edat, Alergia, tipusPacient);
        this.MinutsdesdeInici = MinutsdesdeInici;

        calcularGrauUrgencia();
    }

    @Override
    public void calcularGrauUrgencia() {
        float grau = (float) super.getEdat() / 20;

        int intervals = this.MinutsdesdeInici / 5;
        grau += intervals * 0.1;
        super.setGrauUrgencia(grau);
    }

    public boolean mesdeminuts(int minuts) {
        return this.MinutsdesdeInici > minuts;
    }

    //getters
    public int getMinutsdesdeInici() {
        return MinutsdesdeInici;
    }

    //infoPacient
    @Override
    public void MostrarInfo(){
        super.MostrarInfo();
        System.out.println("Minuts des de l'inici: " + MinutsdesdeInici);
    }
}
