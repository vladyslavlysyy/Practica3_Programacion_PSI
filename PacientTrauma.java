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

    //infoPacient
    @Override
    public void MostrarInfo(){
        super.MostrarInfo();
        System.out.println("Zona de la lesió: " + ZonaLessio);
    }
    
}
