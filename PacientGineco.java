import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Pacient de ginecologia amb les dades pròpies d'un part.
 */
public class PacientGineco extends Pacientfixed {
    private static final long serialVersionUID = 1L;

    private boolean PrimerFill;
    private boolean diabetis;

    //El constructor ja assigna el grau d'urgencia
    /**
     * Inicialitza les dades de ginecologia i calcula el grau d'urgència.
     *
     * @param Nom nom de la pacient
     * @param Edat edat de la pacient
     * @param Alergia indica si té al·lèrgia a algun medicament
     * @param CodiPacient codi identificador de la pacient
     * @param PrimerFill indica si és el primer fill
     * @param diabetis indica si té diabetis gestacional
     */
    public PacientGineco(String Nom, int Edat, boolean Alergia, String CodiPacient, boolean PrimerFill, boolean diabetis) {
        super(Nom, Edat, Alergia, CodiPacient);
        this.PrimerFill = PrimerFill;
        this.diabetis = diabetis;
        super.setTipusPacient(3);

        calcularGrauUrgencia();
    }

    //Calcula el grau de urgencia per a pacients de ginecologia
    /**
     * Calcula l'urgència segons l'edat i les condicions específiques de ginecologia.
     */
    @Override
    public void calcularGrauUrgencia() {
        float grau = (float) (super.getEdat() / 20.0);

        if (PrimerFill) grau += 0.3;
        if (diabetis) grau += 0.5;

        if (grau > 5) {
            grau = 5;
        } else if (grau < 0) {
            grau = 0;
        }
        super.setGrauUrgencia(grau);
    }

    // Getters
    /**
     * Indica si aquest és el primer fill.
     *
     * @return true si és el primer fill; false altrament
     */
    public boolean getPrimerFill() {
        return PrimerFill;
    }

    /**
     * Indica si la pacient té diabetis gestacional.
     *
     * @return true si té diabetis gestacional; false altrament
     */
    public boolean getDiabetis() {
        return diabetis;
    }

    /**
     * Retorna les dades comunes i les dades específiques de ginecologia.
     *
     * @return dades del pacient de ginecologia
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nPrimer fill: " + PrimerFill
                + "\nDiabetis gestacional: " + diabetis;
    }

    //infoPacient
    /**
     * Mostra les dades comunes i les dades específiques de ginecologia.
     */
    @Override 
    public void MostrarInfo(){
        super.MostrarInfo();
        System.out.println("Primer fill: " + PrimerFill);
        System.out.println("Diabetis: " + diabetis);
    }

    /**
     * Desa les dades comunes i les dades específiques de ginecologia a Pacients.txt.
     */

    @Override
    public void guardarPacientFitxer(){
        super.guardarPacientFitxer();
        try (BufferedWriter escriptura = new BufferedWriter(new FileWriter("Pacients.txt", true))) {
            escriptura.write("Primer fill: " + PrimerFill);
            escriptura.newLine();
            escriptura.write("Diabetis gestacional: " + diabetis);
            escriptura.newLine();
            escriptura.newLine();
        } catch (IOException e) {
            System.out.println("Error al guardar el pacient: " + e.getMessage());
        }
    }
}
