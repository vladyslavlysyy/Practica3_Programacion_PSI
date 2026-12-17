import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Pacient classificat a la categoria altres, amb informació addicional lliure.
 */
public class PacientAltres extends Pacientfixed {
    private static final long serialVersionUID = 1L;

    private String Info;

    /**
     * Inicialitza el pacient i calcula la seva urgència.
     *
     * @param Nom nom del pacient
     * @param Edat edat del pacient
     * @param Alergia indica si té al·lèrgia a algun medicament
     * @param CodiPacient codi identificador del pacient
     * @param Info informació addicional indicada pel pacient
     */
    public PacientAltres(String Nom, int Edat, boolean Alergia, String CodiPacient, String Info) {
        super(Nom, Edat, Alergia, CodiPacient);
        this.Info = Info;
        super.setTipusPacient(4);
        calcularGrauUrgencia();
    }

    //getters
    /**
     * Retorna la informació addicional indicada pel pacient.
     *
     * @return informació addicional
     */
    public String InfoAltres() {
        return Info;
    }

    /**
     * Retorna les dades comunes i la informació addicional.
     *
     * @return dades del pacient d'altres especialitats
     */
    @Override
    public String toString() {
        return super.toString() + "\nInformació addicional: " + Info;
    }

    //infoPacient
    /**
     * Mostra les dades comunes del pacient i la informació addicional.
     */
    @Override
    public void MostrarInfo(){
        super.MostrarInfo();
        System.out.println("Informació addicional: " + Info);
    }

    /**
     * Desa les dades comunes i la informació addicional a Pacients.txt.
     */
    @Override
    public void guardarPacientFitxer(){
        super.guardarPacientFitxer();
        try (BufferedWriter escriptura = new BufferedWriter(new FileWriter("Pacients.txt", true))) {
            escriptura.write("Informació addicional: " + Info);
            escriptura.newLine();
            escriptura.newLine();
        } catch (IOException e) {
            System.out.println("Error al guardar el pacient: " + e.getMessage());
        }
    }
}
