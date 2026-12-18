import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Joc de proves de les classes de pacients i de la sala d'espera.
 *
 * Executar des del directori del projecte:
 * javac *.java
 * java ProvesBasicas
 */
public class ProvesBasicas {
    private static int provesExecutades;

    public static void main(String[] args) throws IOException, ClassNotFoundException, SalaPlena {
        provarPacientsIEspecialitats();
        provarGrauUrgenciaLimitat();
        provarIncrementUrgencia();
        provarIncrementSala();
        provarSalaBuida();
        provarAfegirISalaPlena();
        provarConsultesISignatura();
        provarAtendrePacient();
        provarRepresentacioSala();
        provarSerialitzacio();
        provarCarregarFitxerProva();
        provarGuardarDades();
        System.out.println("Proves superades: " + provesExecutades);
    }

    private static void provarPacientsIEspecialitats() {
        PacientTrauma trauma = new PacientTrauma("Pau", 66, true, "P001", "braç");
        comprovar(trauma.getTipusPacient() == 2, "El tipus de traumatologia és 2");
        comprovar(trauma.getAlergia(), "Es conserva l'al·lèrgia");
        comprovar(gairebeIgual(trauma.getGrauUrgencia(), 3.3f),
                "Urgència de traumatologia segons l'edat");
        comprovar("braç".equals(trauma.getZonaLessio()), "Es conserva la zona de la lesió");

        PacientGineco gineco = new PacientGineco("Laia", 30, false, "P002", false, true);
        comprovar(gineco.getTipusPacient() == 3, "El tipus de ginecologia és 3");
        comprovar(gairebeIgual(gineco.getGrauUrgencia(), 2.0f),
                "La diabetis gestacional suma 0,5");
        PacientGineco primerFill = new PacientGineco("Anna", 30, false, "P003", true, false);
        comprovar(gairebeIgual(primerFill.getGrauUrgencia(), 1.8f),
                "El primer fill suma 0,3");

        PacientCardio cardio = new PacientCardio("Joan", 50, false, "P004", 22);
        comprovar(cardio.getTipusPacient() == 1, "El tipus de cardiologia és 1");
        comprovar(gairebeIgual(cardio.getGrauUrgencia(), 2.9f),
                "Cardiologia suma 0,1 per cada 5 minuts complets");
        comprovar(cardio.mesdeminuts(20), "Es detecten més minuts que el llindar");
        comprovar(!cardio.mesdeminuts(22), "El llindar de minuts és estricte");

        PacientAltres altres = new PacientAltres("Marta", 17, false, "P005", "dolor abdominal");
        comprovar(altres.getTipusPacient() == 4, "El tipus d'altres és 4");
        comprovar(gairebeIgual(altres.getGrauUrgencia(), 0.85f),
                "Urgència bàsica segons l'edat");
        comprovar("dolor abdominal".equals(altres.InfoAltres()),
                "Es conserva la informació addicional");
    }

    private static void provarGrauUrgenciaLimitat() {
        PacientTrauma pacientGran = new PacientTrauma("Joan", 120, false, "P006", "cama");
        comprovar(gairebeIgual(pacientGran.getGrauUrgencia(), 5.0f),
                "El grau d'urgència no supera 5");

        PacientAltres pacient = new PacientAltres("Nil", 20, false, "P007", "febre");
        pacient.setGrauUrgencia(-1.0f);
        comprovar(gairebeIgual(pacient.getGrauUrgencia(), 0.0f),
                "El grau d'urgència no baixa de 0");
    }

    private static void provarIncrementUrgencia() {
        PacientAltres pacient = new PacientAltres("Berta", 40, false, "P008", "mareig");
        pacient.augmentarGrauUrgencia(0.5f);
        comprovar(gairebeIgual(pacient.getGrauUrgencia(), 2.5f),
                "S'incrementa el grau d'urgència");
        pacient.augmentarGrauUrgencia(4.0f);
        comprovar(gairebeIgual(pacient.getGrauUrgencia(), 5.0f),
                "L'increment queda limitat a 5");
    }

    private static void provarIncrementSala() throws SalaPlena {
        SalaDeEspera sala = new SalaDeEspera();
        PacientAltres pacient1 = new PacientAltres("Pau", 40, false, "I01", "prova");
        PacientAltres pacient2 = new PacientAltres("Laia", 98, false, "I02", "prova");
        sala.afegir(pacient1);
        sala.afegir(pacient2);

        sala.incrementarGrauUrgencia(0.5f);
        comprovar(gairebeIgual(pacient1.getGrauUrgencia(), 2.5f),
                "La sala incrementa l'urgència del primer pacient");
        comprovar(gairebeIgual(pacient2.getGrauUrgencia(), 5.0f),
                "La sala limita a 5 l'increment de cada pacient");
    }

    private static void provarSalaBuida() {
        SalaDeEspera sala = new SalaDeEspera();
        comprovar(sala.getNElem() == 0, "La sala comença buida");
        comprovar(sala.totalAlergics() == 0, "No hi ha al·lèrgies en una sala buida");
        comprovar(sala.donesDiabetes() == 0, "No hi ha diabetis en una sala buida");
        comprovar(sala.pacientsCardioXminuts(10) == 0,
                "No hi ha pacients de cardiologia en una sala buida");

        try {
            sala.treurePacientMesUrgent();
            comprovar(false, "No es pot atendre un pacient si la sala és buida");
        } catch (SalaBuida e) {
            comprovar(true, "S'activa SalaBuida quan s'intenta atendre una sala buida");
        }
    }

    private static void provarAfegirISalaPlena() throws SalaPlena {
        SalaDeEspera sala = new SalaDeEspera();

        try {
            sala.afegir(null);
            comprovar(false, "La sala no ha d'acceptar null");
        } catch (IllegalArgumentException e) {
            comprovar(true, "La sala rebutja null");
        }

        for (int i = 0; i < 30; i++) {
            sala.afegir(new PacientAltres("Pacient" + i, 25, false, "X" + i, "prova"));
        }
        comprovar(sala.getNElem() == 30, "La sala accepta fins a 30 pacients");

        try {
            sala.afegir(new PacientAltres("Extra", 40, false, "X30", "prova"));
            comprovar(false, "La sala no ha d'acceptar el pacient 31");
        } catch (SalaPlena e) {
            comprovar(sala.getNElem() == 30, "La sala plena conserva els 30 pacients");
        }
    }

    private static void provarConsultesISignatura() throws SalaPlena {
        SalaDeEspera sala = new SalaDeEspera();
        PacientCardio cardio1 = new PacientCardio("Joan", 50, false, "C01", 22);
        PacientCardio cardio2 = new PacientCardio("Pere", 30, false, "C02", 9);
        PacientTrauma trauma = new PacientTrauma("Pau", 66, true, "T01", "braç");
        PacientGineco diabetis = new PacientGineco("Laia", 30, false, "G01", false, true);
        PacientGineco senseDiabetis = new PacientGineco("Anna", 30, false, "G02", true, false);
        PacientAltres altres = new PacientAltres("Marta", 17, false, "A01", "febre");

        sala.afegir(cardio1);
        sala.afegir(cardio2);
        sala.afegir(trauma);
        sala.afegir(diabetis);
        sala.afegir(senseDiabetis);
        sala.afegir(altres);

        comprovar(sala.pacientsXespecialitat("Cardiologia") == 2,
                "Es compten els pacients de cardiologia");
        comprovar(sala.pacientsXespecialitat("Ginecologia") == 2,
                "Es compten els pacients de ginecologia");
        comprovar(sala.pacientsXespecialitat("Inexistent") == 0,
                "Una especialitat desconeguda no compta pacients");
        comprovar(gairebeIgual(sala.grauMaxEsp("Cardiologia"), 2.9f),
                "Es troba el grau màxim d'una especialitat");
        comprovar(sala.totalAlergics() == 1, "Es compten els pacients amb al·lèrgia");
        comprovar(sala.donesDiabetes() == 1,
                "Es compten les pacients amb diabetis gestacional");
        comprovar(sala.pacientsCardioXminuts(20) == 1,
                "Es compten els pacients cardio per sobre del llindar de minuts");
        comprovar(sala.pacientsCardioXminuts(22) == 0,
                "La consulta de minuts utilitza un llindar estricte");

        sala.assignarGrauPacient("C01", 4.2f);
        comprovar(gairebeIgual(cardio1.getGrauUrgencia(), 4.2f),
                "S'assigna el grau al pacient amb el codi indicat");
    }

    private static void provarAtendrePacient() throws SalaPlena {
        SalaDeEspera sala = new SalaDeEspera();
        PacientAltres menysUrgent = new PacientAltres("Nil", 20, false, "R01", "febre");
        PacientGineco mesUrgent = new PacientGineco("Eva", 80, false, "R02", true, true);
        sala.afegir(menysUrgent);
        sala.afegir(mesUrgent);

        try {
            Pacientfixed ates = sala.treurePacientMesUrgent();
            comprovar(ates.getCodiPacient().equals("R02"),
                    "S'extreu el pacient amb el grau d'urgència més alt");
            comprovar(sala.getNElem() == 1, "S'actualitza el nombre de pacients després d'atendre");
            sala.treurePacientMesUrgent();
            try {
                sala.treurePacientMesUrgent();
                comprovar(false, "La sala buida ha de llançar SalaBuida");
            } catch (SalaBuida e) {
                comprovar(true, "S'activa SalaBuida després d'extreure l'últim pacient");
            }
        } catch (SalaBuida e) {
            comprovar(false, "No s'esperava una sala buida");
        }
    }

    private static void provarRepresentacioSala() throws SalaPlena {
        SalaDeEspera sala = new SalaDeEspera();
        sala.afegir(new PacientCardio("Joan", 50, false, "V01", 22));
        String text = sala.toString();
        comprovar(text.contains("V01"), "La representació de la sala inclou el codi");
        comprovar(text.contains("Cardiologia"), "La representació inclou l'especialitat");
        comprovar(text.contains("Minuts des de l'inici: 22"),
                "La representació inclou les dades específiques del pacient");
    }

    private static void provarSerialitzacio() throws IOException, ClassNotFoundException, SalaPlena {
        SalaDeEspera salaOriginal = new SalaDeEspera();
        salaOriginal.afegir(new PacientCardio("Marc", 21, false, "S01", 5));
        salaOriginal.afegir(new PacientTrauma("Sebas", 65, true, "S02", "peu"));
        salaOriginal.guardarDades();

        SalaDeEspera salaCarregada = new SalaDeEspera();
        salaCarregada.afegir(new PacientAltres("Antic", 40, false, "OLD", "no ha de quedar"));
        salaCarregada.carregarDades();
        comprovar(salaCarregada.getNElem() == 2,
                "La serialització carrega el nombre correcte de pacients a la sala");
        comprovar(salaCarregada.getPacient(0) instanceof PacientCardio
                        && salaCarregada.getPacient(0).getCodiPacient().equals("S01")
                        && ((PacientCardio) salaCarregada.getPacient(0)).getMinutsdesdeInici() == 5,
                "Es recuperen el tipus i les dades específiques de cardiologia");
        comprovar(salaCarregada.getPacient(1) instanceof PacientTrauma
                        && salaCarregada.getPacient(1).getCodiPacient().equals("S02")
                        && ((PacientTrauma) salaCarregada.getPacient(1)).getZonaLessio().equals("peu"),
                "Es recuperen el tipus i les dades específiques de traumatologia");
    }

    private static void provarCarregarFitxerProva() throws SalaPlena {
        SalaDeEspera sala = new SalaDeEspera();
        sala.carregarPacientsProva("pacientsProva.txt");
        comprovar(sala.getNElem() == 15, "Es carreguen els pacients del fitxer de prova");

        sala.carregarPacientsProva("pacientsProva.txt");
        comprovar(sala.getNElem() == 30, "La càrrega omple la sala fins a 30");
        try {
            sala.carregarPacientsProva("pacientsProva.txt");
            comprovar(false, "La càrrega ha de llançar SalaPlena quan s'esgota la capacitat");
        } catch (SalaPlena e) {
            comprovar(sala.getNElem() == 30,
                    "La sala conserva la capacitat màxima després de l'excepció");
        }
    }

    private static void provarGuardarDades() throws IOException {
        File fitxerProva = new File("Pacients.txt");
        try (BufferedWriter escriptura = new BufferedWriter(new FileWriter(fitxerProva))) {
            escriptura.write("");
        }

        new PacientTrauma("Pere", 66, true, "P101", "braç").guardarPacientFitxer();
        new PacientGineco("Laia", 30, false, "P102", true, true).guardarPacientFitxer();
        new PacientCardio("Joan", 50, false, "P103", 22).guardarPacientFitxer();
        new PacientAltres("Marta", 17, false, "P104", "dolor abdominal").guardarPacientFitxer();

        StringBuilder contingut = new StringBuilder();
        try (BufferedReader lectura = new BufferedReader(new FileReader(fitxerProva))) {
            String linia;
            while ((linia = lectura.readLine()) != null) {
                contingut.append(linia).append('\n');
            }
        }

        comprovar(ocurrencias(contingut.toString(), "Codi: P") == 4,
                "Cada pacient es desa en un bloc separat");
        comprovar(contingut.indexOf("Zona de la lesió: braç") >= 0,
                "Es desa la dada específica de traumatologia");
        comprovar(contingut.indexOf("Primer fill: true") >= 0
                        && contingut.indexOf("Diabetis gestacional: true") >= 0,
                "Es desen les dades específiques de ginecologia");
        comprovar(contingut.indexOf("Minuts des de l'inici: 22") >= 0,
                "Es desen els minuts de cardiologia");
        comprovar(contingut.indexOf("Informació addicional: dolor abdominal") >= 0,
                "Es desa la informació addicional");
        System.out.println("Dades de prova desades a Pacients.txt");
    }

    private static int ocurrencias(String text, String cerca) {
        int total = 0;
        int posicio = 0;
        while ((posicio = text.indexOf(cerca, posicio)) >= 0) {
            total++;
            posicio += cerca.length();
        }
        return total;
    }

    private static boolean gairebeIgual(float actual, float esperat) {
        return Math.abs(actual - esperat) < 0.0001f;
    }

    private static void comprovar(boolean correcte, String missatge) {
        if (!correcte) {
            throw new AssertionError(missatge);
        }
        provesExecutades++;
    }
}
