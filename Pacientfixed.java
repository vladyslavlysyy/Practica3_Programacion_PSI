import java.io.Serializable;
import java.io.BufferedWriter;
import java.io.FileWriter;
public abstract class Pacientfixed implements Serializable{
    private String Nom;
    private int Edat;
    private boolean Alergia;
    private String id;
    private String especialitat;
    private float grauUrgencia;

    static final long serialVersionUID = 1;
    

    public Pacientfixed(String Nom, int Edat, boolean Alergia, String id, String esp) {
        this.Nom = Nom;
        this.Edat = Edat;
        this.Alergia = Alergia;
        this.id = id;
        this.especialitat = esp;
    }

    //grauUrgencia
    public void calcularGrauUrgencia() {
        if(Edat <= 100){
            this.grauUrgencia = (float) this.Edat / 20;
        }else{
            grauUrgencia = 5f;
        }
    }

    public void augmentarGrauUrgencia(float increment) {
        this.grauUrgencia += increment;
        if(grauUrgencia > 5){
            grauUrgencia = 5f;
        }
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
    public String getId() {
        return id;
    }
    public String getEsp(){
        return especialitat;
    }

    public boolean teDiabetis() { 
        return false; 
    }

    public int getMinutsdesdeInici(){
        return 0;
    }

    
    public String exId(){
        return this.id;
    }
    

    // Setters
    public void setGrauUrgencia(float grauUrgencia) {
        this.grauUrgencia = grauUrgencia;
    }

    public void guardarPacientFitxer(){
        int numdades = 5;

        try (BufferedWriter escriptura = new BufferedWriter(new FileWriter("Pacients.txt"))) {
            for (int i = 0; i < numdades; i++) {
                switch (i) {
                    case 0:
                        escriptura.write("Nom: " + Nom);
                        escriptura.newLine();
                        break;
                        
                    case 1:
                        escriptura.write("Edat: " + Integer.toString(Edat));
                        escriptura.newLine();
                        break;
                        
                    case 2:
                        escriptura.write("Alergia: " + Boolean.toString(Alergia));
                        escriptura.newLine();
                        break;
                    case 3:
                        escriptura.write("Tipus de pacient: " + id);
                        escriptura.newLine();
                        break;
                    case 4:
                        escriptura.write("Grau d'urgència: " + Float.toString(grauUrgencia));
                        escriptura.newLine();
                        break;
                }
            }
        } catch (java.io.IOException e) {
            System.out.println("Error al guardar el pacient al fitxer.");
        }
    }

    //infoPacient
    public void toStringPacient() {
        System.out.println("Nom: " + Nom);
        System.out.println("Edat: " + Edat);
        System.out.println("Alergia: " + Alergia);
        System.out.println("Identificador: " + id);
        System.out.println("Grau d'urgència: " + grauUrgencia);
    }

    public void MostrarInfo() {
        toStringPacient(); //Printea la info general
    }   


}
