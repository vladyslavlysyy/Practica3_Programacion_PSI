import java.io.BufferedWriter;
import java.io.FileWriter;

public abstract class Pacientfixed {
    private String Nom;
    private int Edat;
    private boolean Alergia;
    private int tipusPacient;

    private float grauUrgencia;

    public Pacientfixed(String Nom, int Edat, boolean Alergia) {
        this.Nom = Nom;
        this.Edat = Edat;
        this.Alergia = Alergia;
       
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
        if (grauUrgencia < 0) {
            this.grauUrgencia = 0;
        } else if (grauUrgencia > 5) {
            this.grauUrgencia = 5;
        } else {
            this.grauUrgencia = grauUrgencia;
        }
        
        this.grauUrgencia = grauUrgencia;
    }

    public void setTipusPacient(int tipusPacient) {
        this.tipusPacient = tipusPacient;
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

    public int NumDades() {
        return 5; //Nom, Edat, Alergia, TipusPacient, GrauUrgencia
    }

    public void guardarPacientFitxer(){
        int numdades = NumDades();

        try (BufferedWriter escriptura = new BufferedWriter(new FileWriter("Pacients.txt"))) {
            for (int i = 0; i < numdades; i++) {
                switch (i) {
                    case 0:
                        escriptura.write("Nom: " + Nom);
                        
                    case 1:
                        escriptura.write("Edat: " + Integer.toString(Edat));
                        
                    case 2:
                        escriptura.write("Alergia: " + Boolean.toString(Alergia));
                        
                    case 3:
                        escriptura.write("Tipus de pacient: " + Integer.toString(tipusPacient));
                    
                    case 4:
                        escriptura.write("Grau d'urgència: " + Float.toString(grauUrgencia));
                        
                }
            }
        } catch (java.io.IOException e) {
            System.out.println("Error al guardar el pacient al fitxer.");
        }
    }
    


}
