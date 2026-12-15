import java.io.Serializable;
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

    public void guardarPacientFitxer(){
        //Ni idea
    }

    


}
