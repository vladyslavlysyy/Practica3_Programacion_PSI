
public class Traumatologia{
    private int CAPACITATMAX = 30;
    private Pacient[] PacientsTraumatologia = new Pacient[CAPACITATMAX];

    public Traumatologia() {
    }
    
    public void AfegirPacientTraumatologia(Pacient pacient) {
        boolean pacientAfegit = false;
        int i = 0;
        while (!pacientAfegit && NumPacientsTraumatologia() < CAPACITATMAX) {
            
            if (PacientsTraumatologia[i] == null) {
                PacientsTraumatologia[i] = pacient;
                pacientAfegit = true;
            } else {
                i++;
                }
            }
            if (!pacientAfegit) {
                System.out.println("No hi ha espai disponible per afegir més pacients a Traumatologia.");
            }
        }
    
    public void TreurePacientTraumatologia(Pacient pacient) {
        boolean pacientTret = false;
        int i = 0;
        while (!pacientTret && i < CAPACITATMAX) {
            if (PacientsTraumatologia[i] != null && PacientsTraumatologia[i].equals(pacient)) {
                PacientsTraumatologia[i] = null;
                pacientTret = true;
            } else {
                i++;
            }
        }
        if (!pacientTret) {
            System.out.println("El pacient no es troba a Traumatologia.");
        }
    }

    public int PacientMesUrgent() {
    int indexMesUrgent = -1;
    float grauUrgenciaMesAlt = -1;

    for (int i = 0; i < CAPACITATMAX; i++) {
        if (PacientsTraumatologia[i] != null) {
            float grauUrgenciaActual = PacientsTraumatologia[i].getGrauUrgencia();
            if (grauUrgenciaActual > grauUrgenciaMesAlt) {
                grauUrgenciaMesAlt = grauUrgenciaActual;
                indexMesUrgent = i;
            }
        }
    }

        return indexMesUrgent;
    }

    public void TreurePacientMesUrgent() {
        int indexMesUrgent = PacientMesUrgent();
        if (indexMesUrgent != -1) {
            PacientsTraumatologia[indexMesUrgent] = null;
        }
    }

    public int NumPacientsTraumatologia() {
        int count = 0;
        for (int i = 0; i < CAPACITATMAX; i++) {
            if (PacientsTraumatologia[i] != null) {
                count++;
            }
        }
        return count;
    }

    public int NumPacientsAlergicsTraumatologia(){
        int count = 0;
        for (int i = 0; i < CAPACITATMAX; i++) {
            if (PacientsTraumatologia[i] != null && PacientsTraumatologia[i].getAlergia()) {
                count++;
            }
        }
        return count;
    }

    public void GuardarDadesPacientsTraumatologia(){
        //Ni idea de com guardar algo en un fitxer lol
    }
    public void CarregarDadesPacientsTraumatologia(){
        //No cal dir res tat?
    }


}
