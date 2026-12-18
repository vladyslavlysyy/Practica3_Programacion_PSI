import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;

/**
 * Classe base que conté les dades i operacions comunes dels pacients.
 */
public abstract class Pacientfixed implements Serializable {
    private static final long serialVersionUID = 1L;

    private String Nom;
    private int Edat;
    private boolean Alergia;
    private String CodiPacient;
    private int tipusPacient;

    private float grauUrgencia;

    /**
     * Inicialitza les dades comunes a tots els tipus de pacient.
     *
     * @param Nom nom del pacient
     * @param Edat edat del pacient
     * @param Alergia indica si té al·lèrgia a algun medicament
     * @param CodiPacient codi identificador del pacient
     */
    public Pacientfixed(String Nom, int Edat, boolean Alergia, String CodiPacient) {
        this.Nom = Nom;
        this.Edat = Edat;
        this.Alergia = Alergia;
        this.CodiPacient = CodiPacient;
    }

    //grauUrgencia
    /**
     * Calcula el grau d'urgència bàsic a partir de l'edat del pacient.
     */
    public void calcularGrauUrgencia() {
        float grau = (float) this.Edat / 20;
        setGrauUrgencia(grau);
    }

    /**
     * Incrementa el grau d'urgència sense permetre valors superiors a 5.
     *
     * @param increment quantitat que s'afegeix al grau d'urgència
     */
    public void augmentarGrauUrgencia(float increment) {
        if (increment < 0) {
            System.out.println("Increment te que ser positiu.");

        } else {
            this.grauUrgencia += increment;
            if (this.grauUrgencia > 5) {
                this.grauUrgencia = 5;
            }
        }
    }


    // Getters
    /**
     * Retorna el grau d'urgència actual del pacient.
     *
     * @return grau d'urgència actual
     */
    public float getGrauUrgencia() {
        return grauUrgencia;
    }

    /**
     * Retorna el nom del pacient.
     *
     * @return nom del pacient
     */
    public String getNom() {
        return Nom;
    }

    /**
     * Retorna l'edat del pacient.
     *
     * @return edat del pacient
     */
    public int getEdat() {
        return Edat;
    }

    /**
     * Indica si el pacient té al·lèrgia a algun medicament.
     *
     * @return true si té al·lèrgia; false altrament
     */
    public boolean getAlergia() {
        return Alergia;
    }

    /**
     * Retorna el codi numèric del tipus de pacient.
     *
     * @return codi del tipus de pacient
     */
    public int getTipusPacient() {
        return tipusPacient;
    }

    /**
     * Retorna el codi identificador del pacient.
     *
     * @return codi identificador del pacient
     */
    public String getCodiPacient() {
        return CodiPacient;
    }

    /**
     * Retorna una descripció textual del tipus de pacient segons el codi.
     *
     * @return descripció del tipus de pacient
     */
    public String getEsp(){
        String aux;
        aux = switch (tipusPacient) {
            case 1 -> "Cardiologia";
            case 2 -> "Traumatologia";
            case 3 -> "Ginecologia";
            case 4 -> "Altres";
            default -> "Desconegut";
        };
        return aux;
    }
    

    // Setters
    /**
     * Assigna el grau d'urgència, limitant-lo al rang de 0 a 5.
     *
     * @param grauUrgencia nou grau d'urgència
     */
    public void setGrauUrgencia(float grauUrgencia) {
        if (grauUrgencia < 0) {
            this.grauUrgencia = 0;
        } else if (grauUrgencia > 5) {
            this.grauUrgencia = 5;
        } else {
            this.grauUrgencia = grauUrgencia;
        }
    }

    /**
     * Assigna el codi del tipus de pacient.
     *
     * @param tipusPacient codi del tipus de pacient
     */
    public void setTipusPacient(int tipusPacient) {
        this.tipusPacient = tipusPacient;
    }


    //infoPacient
    /**
     * Retorna les dades comunes del pacient en format textual.
     *
     * @return cadena amb les dades comunes del pacient
     */
    public String toStringPacient() {
        return "Nom: " + Nom + "; Codi: " + CodiPacient + "; Tipus: " + getEsp()
                            + "; Edat: " + Edat + "; Al·lèrgia: " + Alergia 
                            + "; Grau d'urgència: " + grauUrgencia;
    }

    /**
     * Mostra les dades comunes del pacient.
     */
    public void MostrarInfo() {
        System.out.println(toStringPacient());
    }

    /**
     * Retorna les dades comunes del pacient en format textual.
     *
     * @return dades comunes del pacient
     */
    @Override
    public String toString() {
        return "Codi: " + CodiPacient
                + "\nNom: " + Nom
                + "\nEdat: " + Edat
                + "\nAl·lèrgia: " + Alergia
                + "\nTipus de pacient: " + getEsp()
                + "\nGrau d'urgència: " + grauUrgencia;
    }

    /**
     * Retorna el nombre de dades comunes del pacient.
     *
     * @return nombre de dades comunes
     */
    public int NumDades() {
        return 6; //Nom, Edat, Alergia, CodiPacient, TipusPacient, GrauUrgencia
    }

    /**
     * Desa les dades comunes del pacient, cadascuna en una línia de Pacients.txt.
     */
    public void guardarPacientFitxer() { //Cal arreglar
        try (BufferedWriter escriptura = new BufferedWriter(new FileWriter("Pacients.txt", true))) {
            escriptura.write("Codi: " + CodiPacient);
            escriptura.newLine();
            escriptura.write("Nom: " + Nom);
            escriptura.newLine();
            escriptura.write("Edat: " + Edat);
            escriptura.newLine();
            escriptura.write("Al·lèrgia: " + Alergia);
            escriptura.newLine();
            escriptura.write("Tipus de pacient: " + tipusPacient);
            escriptura.newLine();
            escriptura.write("Grau d'urgència: " + grauUrgencia);
            escriptura.newLine();
        } catch (IOException e) {
            System.out.println("Error al guardar el pacient: " + e.getMessage());
        }
    }
    


}
