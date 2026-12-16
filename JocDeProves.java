public class JocDeProves {
    private static SalaDeEspera sala;
    private static PacientCardio pc1, pc2;
    private static PacientTrauma pt1;
    private static PacientGineco pg1, pg2;

    public static void main(String[] args) {
        creacioPacients();
        comprovacioSalaBuida();
        comprovacioAfegirISalaPlena();
        comprovacioAssignarIIncrementarUrgencia();
        comprovacioConsultes();
        comprovacioMostrarInfo();
        comprovacioAtendreMesUrgentFitxer();
        comprovacioSerialitzacio();
        comprovacioCarregarFitxerProva();
    }

    /**
     * Prova la creació de diferents tipus de pacients i l'afegit a la sala.
     */
    private static void creacioPacients() {
            
            try{
                sala = new SalaDeEspera();
                pc1 = new PacientCardio("m", 20, false, "1", 27);
                pt1 = new PacientTrauma("q", 30, false, "2", "bras");
                pc2 = new PacientCardio("a", 20, false, "3", 5);
                pg1 = new PacientGineco("s", 30, true, "4", true, true);
                pg2 = new PacientGineco("t", 30, false, "5", false, false);
                sala.afegir(pc1);
                sala.afegir(pt1);
                sala.afegir(pc2);
                
            } catch (SalaPlena e) {
                System.out.println(e.getMessage());
            }
    
        System.out.println("Cardio 1 grau: " + pc1.getGrauUrgencia());
        System.out.println("Trauma 1 grau: " + pt1.getGrauUrgencia());
        System.out.println("Cardio 2 grau: " + pc2.getGrauUrgencia());
        System.out.println("Gineco 1 grau: " + pg1.getGrauUrgencia());
        System.out.println("Gineco 2 grau: " + pg2.getGrauUrgencia());
        }

    /**
     * Comprova el comportament de la sala quan està buida.
     */
    private static void comprovacioSalaBuida() {
        System.out.println("\n--- 2. COMPROVACIO SALA BUIDA (nElem == 0) ---");
        sala = new SalaDeEspera();
        System.out.println("Num elements inicial: " + sala.getNElem());
        System.out.println("Alergics en sala buida: " + sala.totalAlergics());
        System.out.println("Dones diabetis en sala buida: " + sala.donesDiabetes());
        System.out.println("Cardio > 10 min en sala buida: " + sala.pacientsCardioXminuts(10));

        try {
            if (sala.getNElem() == 0) {
                throw new SalaBuida();
            }
        } catch (SalaBuida e) {
            System.out.println(e.getMessage());
        }
    }

     /**
     * Comprova l'afegit de pacients i el límit màxim (excepció SalaPlena).
     */
    private static void comprovacioAfegirISalaPlena() {
        System.out.println("\n--- 3. AFEGIR PACIENTS I PROVA SALA PLENA (MAX 30) ---");
        sala = new SalaDeEspera();
        try {
            sala.afegir(pc1);
            sala.afegir(pc2);
            sala.afegir(pt1);
            sala.afegir(pg1);
            sala.afegir(pg2);
            System.out.println("Pacients afegits correctament. Total: " + sala.getNElem());

            //omplir fins a 30 per forçar SalaPlena
            for (int i = sala.getNElem(); i < 30; i++) {
                sala.afegir(new PacientTrauma("Pacient" + i, 25, false, "X" + i, "Cama"));
            }
            System.out.println("Sala plena. Total elements: " + sala.getNElem());

            //ultim
            sala.afegir(new PacientCardio("Extra", 40, false, "C99", 15));
        } catch (SalaPlena e) {
            System.out.println(e.getMessage());
        }
    }

     /**
     * Comprova l'assignació manual i l'increment del grau d'urgència.
     */
    private static void comprovacioAssignarIIncrementarUrgencia() {
        System.out.println("\n--- 4. ASSIGNAR GRAU I INCREMENTAR URGENCIA ---");
        sala = new SalaDeEspera();
        try {
            sala.afegir(pc2);
            sala.afegir(pg2);
        } catch (SalaPlena e) {
            System.out.println(e.getMessage());
        }

        //assignacio grau
        sala.assignarGrauPacient("3", 4.2f);
        System.out.println("Nou grau Cardio 2 : " + pc2.getGrauUrgencia());

        // Incrementar urgencia a tots amb sostre maxim 5.0f
        pc2.augmentarGrauUrgencia(2.0f);
        pg2.augmentarGrauUrgencia(1.0f);
        System.out.println("Cardio 2(5+): " + pc2.getGrauUrgencia());
        System.out.println("Gineco 2: " + pg2.getGrauUrgencia());
    }

    /**
     * Comprova les consultes estadístiques i de filtratge de la sala.
     */
    private static void comprovacioConsultes() {
        System.out.println("\n--- 5. COMPROVACIO CONSULTES ---");
        sala = new SalaDeEspera();
        try {
            sala.afegir(pc1);
            sala.afegir(pc2);
            sala.afegir(pt1);
            sala.afegir(pg1);
            sala.afegir(pg2);
        } catch (SalaPlena e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Pacients Cardiologia: " + sala.pacientsXespecialitat("Cardiologia"));
        System.out.println("Pacients Ginecologia: " + sala.pacientsXespecialitat("Ginecologia"));
        System.out.println("Grau max Cardiologia: " + sala.grauMaxEsp("Cardiologia"));
        System.out.println("Grau max Ginecologia: " + sala.grauMaxEsp("Ginecologia"));
        System.out.println("Total alergics: " + sala.totalAlergics());
        System.out.println("Dones amb diabetis gestacional: " + sala.donesDiabetes());
        System.out.println("Cardio > 10 minuts: " + sala.pacientsCardioXminuts(10));
        System.out.println("Cardio > 30 minuts: " + sala.pacientsCardioXminuts(30));
    }

     /**
     * Comprova la visualització per pantalla de diferents tipus de pacients.
     */
    private static void comprovacioMostrarInfo() {
        System.out.println("\n--- 6. MOSTRAR INFO DE CADA TIPUS DE PACIENT ---");
        pc1.MostrarInfo();
        System.out.println("---");
        pt1.MostrarInfo();
        System.out.println("---");
        pg1.MostrarInfo();
    }

     /**
     * Comprova l'atenció del pacient més urgent, el guardat al fitxer i l'excepció SalaBuida.
     */
    private static void comprovacioAtendreMesUrgentFitxer() {
        System.out.println("\n--- 7. COMPROVACIO OPCIO 4: ATENDRE MES URGENT I GUARDAR FITXER ---");
        sala = new SalaDeEspera();
        PacientAltres pa1 = new PacientAltres("Ser", 30, false, "44O", "Mareig lleu");

        try {
            sala.afegir(pc2);
            sala.afegir(pg1);//mes urgent
            sala.afegir(pa1);
        } catch (SalaPlena e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("Pacients abans d'atendre: " + sala.getNElem());
            Pacientfixed ates = sala.treurePacientMesUrgent();
            System.out.println("Pacient mes urgent ates:");
            ates.MostrarInfo();
            ates.guardarPacientFitxer();
            System.out.println("Pacients despres d'atendre: " + sala.getNElem());

            sala.treurePacientMesUrgent();
            sala.treurePacientMesUrgent();
            sala.treurePacientMesUrgent(); //salabuida
        } catch (SalaBuida e) {
            System.out.println("Excepcio esperada: " + e.getMessage());
        }
    }

    /**
     * Comprova la serialització i deserialització de pacients en pacientSalaEspera.ser.
     */
    private static void comprovacioSerialitzacio() {
        System.out.println("\n--- 8. COMPROVACIO OPCIO 5: SERIALITZACIO I DESERIALITZACIO ---");
        Pacientfixed[] llista = new Pacientfixed[30];
        llista[0] = new PacientCardio("Marc", 21, false, "233P", 5);
        llista[1] = new PacientTrauma("Sebas", 65, true, "18K", "Peu");
        int n = 2;

        System.out.println("Guardant " + n + " pacients al fitxer serialitzat...");
        SalaDeEspera.storeData(llista, n);

        Pacientfixed[] recuperats = new Pacientfixed[30];
        SalaDeEspera.readData(recuperats, n);
        System.out.println("Pacients recuperats del fitxer serialitzat:");
        for (int i = 0; i < n; i++) {
            System.out.println("Recuperat " + (i + 1) + " (" + recuperats[i].getClass().getSimpleName() + "):");
            recuperats[i].MostrarInfo();
        }
    }

    /**
     * Comprova la càrrega massiva de pacients des de pacientsProva.txt i l'excepció SalaPlena.
     */
    private static void comprovacioCarregarFitxerProva() {
        System.out.println("\n--- 9. COMPROVACIO OPCIO 6: CARREGAR PACIENTS DES DE FITXER ---");
        sala = new SalaDeEspera();
        try {
            sala.carregarPacientsProva("pacientsProva.txt");
            System.out.println("Total pacients carregats a la sala: " + sala.getNElem());

            sala.carregarPacientsProva("pacientsProva.txt");
            System.out.println("Total despres de segona carrega: " + sala.getNElem());
            sala.carregarPacientsProva("pacientsProva.txt");
        } catch (SalaPlena e) {
            System.out.println("Excepcio esperada: " + e.getMessage());
        }
    }
}
