import java.io.BufferedWriter;
import java.io.FileWriter;

public class PacientAltres extends Pacientfixed {
    private String Info;

    public PacientAltres(String Nom, int Edat, boolean Alergia, String Info) {
        super(Nom, Edat, Alergia);
        this.Info = Info;
        super.setTipusPacient(4);
        calcularGrauUrgencia();
    }

    //getters
    public String InfoAltres() {
        return Info;
    }

      //infoPacient
    @Override
    public void MostrarInfo(){
        super.MostrarInfo();
        System.out.println("Informació addicional: " + Info);
    }

    @Override 
    public void guardarPacientFitxer(){
        super.guardarPacientFitxer();
        try {
            BufferedWriter escriptura = new BufferedWriter(new FileWriter("Pacients.txt", true));
            escriptura.write("Informació addicional: " + Info);
            escriptura.close();
        } catch (Exception e) {
            System.out.println("Error al guardar el pacient al fitxer.");
        }
    }
}
