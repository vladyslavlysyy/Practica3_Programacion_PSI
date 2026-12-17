import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Pacient de traumatologia amb la zona del cos lesionada.
 */
public class PacientTrauma extends Pacientfixed {
    private static final long serialVersionUID = 1L;

    private String ZonaLessio; ;

    /**
     * Inicialitza el pacient de traumatologia i calcula la seva urgència.
     *
     * @param Nom nom del pacient
     * @param Edat edat del pacient
     * @param Alergia indica si té al·lèrgia a algun medicament
     * @param CodiPacient codi identificador del pacient
     * @param ZonaLessio zona del cos on es troba la lesió
     */
    public PacientTrauma(String Nom, int Edat, boolean Alergia, String CodiPacient, String ZonaLessio) {
        super(Nom, Edat, Alergia, CodiPacient);
        this.ZonaLessio = ZonaLessio;
        super.setTipusPacient(2);

        calcularGrauUrgencia();
    }

    //getters
    /**
     * Retorna la zona del cos on es troba la lesió.
     *
     * @return zona lesionada
     */
    public String getZonaLessio() {
        return ZonaLessio;
    }

    /**
     * Retorna les dades comunes i la zona de la lesió.
     *
     * @return dades del pacient de traumatologia
     */
    @Override
    public String toString() {
        return super.toString() + "\nZona de la lesió: " + ZonaLessio;
    }

    //infoPacient
    /**
     * Mostra les dades comunes del pacient i la zona de la lesió.
     */
    @Override
    public void MostrarInfo(){
        super.MostrarInfo();
        System.out.println("Zona de la lesió: " + ZonaLessio);
    }

    /**
     * Desa les dades comunes i la zona de la lesió a Pacients.txt.
     */

    @Override
    public void guardarPacientFitxer(){
        super.guardarPacientFitxer();
        try (BufferedWriter escriptura = new BufferedWriter(new FileWriter("Pacients.txt", true))) {
            escriptura.write("Zona de la lesió: " + ZonaLessio);
            escriptura.newLine();
            escriptura.newLine();
        } catch (IOException e) {
            System.out.println("Error al guardar el pacient: " + e.getMessage());
        }
    }
    
}
