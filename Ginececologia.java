
public class Ginececologia{
    private int CAPACITATMAX = 30;
    private Pacient[] PacientsGinececologia = new Pacient[CAPACITATMAX];

    public Ginececologia() {
    }

    public void AfegirPacientGinecologia(Pacient pacient) {
        boolean pacientAfegit = false;
        int i = 0;
        while (!pacientAfegit && NumPacientsGinecologia() < CAPACITATMAX) {
            
            if (PacientsGinececologia[i] == null) {
                PacientsGinececologia[i] = pacient;
                pacientAfegit = true;
            } else {
                i++;
                }
            }
            if (!pacientAfegit) {
                System.out.println("No hi ha espai disponible per afegir més pacients a Ginecologia.");
            }
        }
        
    public void TreurePacientGinecologia(Pacient pacient) {
        boolean pacientTret = false;
        int i = 0;
        while (!pacientTret && i < CAPACITATMAX) {
            if (PacientsGinececologia[i] != null && PacientsGinececologia[i].equals(pacient)) {
                PacientsGinececologia[i] = null;
                pacientTret = true;
            } else {
                i++;
            }
        }
        if (!pacientTret) {
            System.out.println("El pacient no es troba a Ginecologia.");
        }
    }

    public int PacientMesUrgent() {
        int indexMesUrgent = -1;
        float grauUrgenciaMesAlt = -1;

        for (int i = 0; i < CAPACITATMAX; i++) {
            if (PacientsGinececologia[i] != null) {
                float grauUrgenciaActual = PacientsGinececologia[i].getGrauUrgencia();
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
            PacientsGinececologia[indexMesUrgent] = null;
        }
    }

    public int NumPacientsGinecologia() {
        int count = 0;
        for (int i = 0; i < CAPACITATMAX; i++) {
            if (PacientsGinececologia[i] != null) {
                count++;
            }
        }
        return count;
    }

    public int NumPacientsAlergicsGinecologia(){
        int count = 0;
        for (int i = 0; i < CAPACITATMAX; i++) {
            if (PacientsGinececologia[i] != null && PacientsGinececologia[i].getAlergia()) {
                count++;
            }
        }
        return count;
    }

    public int NumPacientsDiabeticsGinecologia(){
        int count = 0;
        for (int i = 0; i < CAPACITATMAX; i++) {
            if (PacientsGinececologia[i] != null && PacientsGinececologia[i].getDiabetis()) {
                count++;
            }
        }
        return count;
    }
    

    public void GuardarDadesPacientsGinecologia(){
        //Ni idea de com guardar algo en un fitxer lol
    }
    public void CarregarDadesPacientsGinecologia(){
        //No cal dir res tat?
    }

    public void hola() {
        System.out.println("Hola, sóc la classe Ginecologia!");
    }


}
