import java.io.BufferedWriter;
import java.io.FileWriter;
public class PacientTrauma extends Pacientfixed {
    private String ZonaLessio;

    public PacientTrauma(String Nom, int Edat, boolean Alergia, String id, String ZonaLessio) {
        super(Nom, Edat, Alergia, id, "Traumatologia");
        this.ZonaLessio = ZonaLessio;
        calcularGrauUrgencia();
    }

    //getters
    public String getZonaLessio() {
        return ZonaLessio;
    }


    @Override 
    public void guardarPacientFitxer(){
        super.guardarPacientFitxer();
        try {
            BufferedWriter escriptura = new BufferedWriter(new FileWriter("Pacients.txt", true));
            escriptura.write("Zona de la lesió: " + ZonaLessio);
            escriptura.close();
        } catch (Exception e) {
            System.out.println("Error al guardar el pacient al fitxer.");
        }
    }
    
    //infoPacient
    @Override
    public void MostrarInfo(){
        super.MostrarInfo();
        System.out.println("Zona de la lesió: " + ZonaLessio);
    }
    
}
