import java.io.BufferedWriter;
import java.io.FileWriter;

public class PacientCardio extends Pacientfixed {
    private int MinutsdesdeInici;

    public PacientCardio(String Nom, int Edat, boolean Alergia, String id, int MinutsdesdeInici) {
        super(Nom, Edat, Alergia, id, "Cardiologia");
        this.MinutsdesdeInici = MinutsdesdeInici;

        calcularGrauUrgencia();
    }

    @Override
    public void calcularGrauUrgencia() {
        float grau = (float) super.getEdat() / 20;

        int intervals = this.MinutsdesdeInici / 5;
        grau += intervals * 0.1f;
        if (grau > 5.0f){
           grau = 5.0f; 
        }
        super.setGrauUrgencia(grau);
    }

    public boolean mesdeminuts(int minuts) {
        return this.MinutsdesdeInici > minuts;
    }

    //getters
    @Override 
    public int getMinutsdesdeInici() {
        return this.MinutsdesdeInici;
    }

    @Override 
    public void guardarPacientFitxer(){
        super.guardarPacientFitxer();
        try {
            BufferedWriter escriptura = new BufferedWriter(new FileWriter("Pacients.txt", true));
            escriptura.write("Minuts des de l'inici: " + MinutsdesdeInici);
            escriptura.close();
        } catch (Exception e) {
            System.out.println("Error al guardar el pacient al fitxer.");
        }
    }


    //infoPacient
    @Override
    public void MostrarInfo(){
        super.MostrarInfo();
        System.out.println("Minuts des de l'inici: " + MinutsdesdeInici);
    }
}
