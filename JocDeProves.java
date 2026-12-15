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
    }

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

    private static void comprovacioMostrarInfo() {
        System.out.println("\n--- 6. MOSTRAR INFO DE CADA TIPUS DE PACIENT ---");
        pc1.MostrarInfo();
        System.out.println("---");
        pt1.MostrarInfo();
        System.out.println("---");
        pg1.MostrarInfo();
    }
}
