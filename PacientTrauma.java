public class PacientTrauma extends Pacientfixed {
    private String ZonaLessio; ;

    public PacientTrauma(String Nom, int Edat, boolean Alergia, int tipusPacient, String ZonaLessio) {
        super(Nom, Edat, Alergia, tipusPacient);
        this.ZonaLessio = ZonaLessio;

        calcularGrauUrgencia();
    }
    
}
