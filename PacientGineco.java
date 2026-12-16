import java.io.BufferedWriter;
import java.io.FileWriter;

public class PacientGineco extends Pacientfixed {
    private boolean PrimerFill;
    private boolean diabetis;

    //El constructor ja assigna el grau d'urgencia
    public PacientGineco(String Nom, int Edat, boolean Alergia, String id, boolean PrimerFill, boolean diabetis) {
        super(Nom, Edat, Alergia, id, "Ginecologia");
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

            if (grau > 5f){
                grau = 5f;
            }
       
        super.setGrauUrgencia(grau);
    }

    // Getters
    public boolean getPrimerFill() {
        return PrimerFill;
    }
   
    public boolean getDiabetis() {
        return diabetis;
    }
    
    @Override
    public boolean teDiabetis() {
        return this.diabetis;
    }

    @Override 
    public void guardarPacientFitxer(){
        super.guardarPacientFitxer();
        try {
            BufferedWriter escriptura = new BufferedWriter(new FileWriter("Pacients.txt", true));
            escriptura.write("Primer fill: " + PrimerFill);
            escriptura.write("Diabetis: " + diabetis);
            escriptura.close();
        } catch (Exception e) {
            System.out.println("Error al guardar el pacient al fitxer.");
        }
    }

    //infoPacient
    @Override 
    public void MostrarInfo(){
        super.MostrarInfo();
        System.out.println("Primer fill: " + PrimerFill);
        System.out.println("Diabetis: " + diabetis);
    }
}
