
public class Cardiologia {
    private int CAPACITATMAX = 30;
    private Pacient[] PacientsCardiologia = new Pacient[CAPACITATMAX];

    public Cardiologia() {
    }

    public void AfegirPacientCardiologia(Pacient pacient) {
        boolean pacientAfegit = false;
        int i = 0;
        while (!pacientAfegit && NumPacientsCardiologia() < CAPACITATMAX) {
            
            if (PacientsCardiologia[i] == null) {
                PacientsCardiologia[i] = pacient;
                pacientAfegit = true;
            } else {
                i++;
                }
            }
            if (!pacientAfegit) {
                System.out.println("No hi ha espai disponible per afegir més pacients a Cardiologia.");
            }
        }

    public void TreurePacientCardiologia(Pacient pacient) {
        boolean pacientTret = false;
        int i = 0;
        while (!pacientTret && i < CAPACITATMAX) {
            if (PacientsCardiologia[i] != null && PacientsCardiologia[i].equals(pacient)) {
                PacientsCardiologia[i] = null;
                pacientTret = true;
            } else {
                i++;
            }
        }
        if (!pacientTret) {
            System.out.println("El pacient no es troba a Cardiologia.");
        }
    }
    
    public int PacientMesUrgent() {
    int indexMesUrgent = -1;
     float grauUrgenciaMesAlt = -1;

     for (int i = 0; i < CAPACITATMAX; i++) {
         if (PacientsCardiologia[i] != null) {
            float grauUrgenciaActual = PacientsCardiologia[i].getGrauUrgencia();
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
            PacientsCardiologia[indexMesUrgent] = null;
        }
    }

    public int NumPacientsCardiologia() {
        int count = 0;
        for (int i = 0; i < CAPACITATMAX; i++) {
            if (PacientsCardiologia[i] != null) {
                count++;
            }
        }
        return count;
    }

    public int NumPacientsAlergicsCardiologia(){
        int count = 0;
        for (int i = 0; i < CAPACITATMAX; i++) {
            if (PacientsCardiologia[i] != null && PacientsCardiologia[i].getAlergia()) {
                count++;
            }
        }
        return count;
    }

    public void GuardarDadesPacientsCardiologia(){
        //Ni idea de com guardar algo en un fitxer lol
    }   
    public void CarregarDadesPacientsCardiologia(){
        //No cal dir res tat?
    }

    public int NumPacientsEsperaCardiologia(int MinutsEspera) {
        int count = 0;
        for (int i = 0; i < CAPACITATMAX; i++) {
            if (PacientsCardiologia[i] != null && PacientsCardiologia[i].getMinutsdesdeInici() > MinutsEspera) {
                count++;
            }
        }
        return count;
    }


}
