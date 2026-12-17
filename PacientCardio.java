import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Pacient amb una urgència de cardiologia.
 */
public class PacientCardio extends Pacientfixed {
    private static final long serialVersionUID = 1L;

    private int MinutsdesdeInici;

    /**
     * Inicialitza el pacient de cardiologia i calcula la seva urgència.
     *
     * @param Nom nom del pacient
     * @param Edat edat del pacient
     * @param Alergia indica si té al·lèrgia a algun medicament
     * @param CodiPacient codi identificador del pacient
     * @param MinutsdesdeInici minuts des de l'inici dels símptomes
     */
    public PacientCardio(String Nom, int Edat, boolean Alergia, String CodiPacient, int MinutsdesdeInici) {
        super(Nom, Edat, Alergia, CodiPacient);
        this.MinutsdesdeInici = MinutsdesdeInici;
        super.setTipusPacient(1);

        calcularGrauUrgencia();
    }

    /**
     * Calcula l'urgència segons l'edat i afegeix 0,1 per cada 5 minuts de símptomes.
     */
    @Override
    public void calcularGrauUrgencia() {
        float grau = (float) super.getEdat() / 20;

        int intervals = this.MinutsdesdeInici / 5;
        grau += intervals * 0.1;

        if (grau > 5) {
            grau = 5;
        } else if (grau < 0) {
            grau = 0;
        }
        super.setGrauUrgencia(grau);
    }

    /**
     * Indica si el pacient porta més minuts amb símptomes que els indicats.
     *
     * @param minuts llindar de minuts amb què es compara
     * @return true si el temps del pacient supera el llindar; false altrament
     */
    public boolean mesdeminuts(int minuts) {
        return this.MinutsdesdeInici > minuts;
    }

    //getters
    /**
     * Retorna els minuts transcorreguts des de l'inici dels símptomes.
     *
     * @return minuts des de l'inici dels símptomes
     */
    public int getMinutsdesdeInici() {
        return MinutsdesdeInici;
    }

    /**
     * Retorna les dades comunes i els minuts des de l'inici dels símptomes.
     *
     * @return dades del pacient de cardiologia
     */
    @Override
    public String toString() {
        return super.toString() + "\nMinuts des de l'inici: " + MinutsdesdeInici;
    }

    //infoPacient
    /**
     * Mostra les dades comunes del pacient i els minuts dels símptomes.
     */
    @Override
    public void MostrarInfo(){
        super.MostrarInfo();
        System.out.println("Minuts des de l'inici: " + MinutsdesdeInici);
    }

    /**
     * Desa les dades comunes i els minuts dels símptomes a Pacients.txt.
     */
    @Override
    public void guardarPacientFitxer(){
        super.guardarPacientFitxer();
        try (BufferedWriter escriptura = new BufferedWriter(new FileWriter("Pacients.txt", true))) {
            escriptura.write("Minuts des de l'inici: " + MinutsdesdeInici);
            escriptura.newLine();
            escriptura.newLine();
        } catch (IOException e) {
            System.out.println("Error al guardar el pacient: " + e.getMessage());
        }
    }
}
