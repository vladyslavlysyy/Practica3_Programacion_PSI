
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

//Proves de cada element principal.
public class ProvesBasicas {
    private static int provesExecutades;

    public static void main(String[] args) throws IOException {
        provarPacientsIEspecialitats();
        provarGrauUrgenciaLimitat();
        provarIncrementUrgencia();
        provarGuardarDades();
        System.out.println("Proves superades: " + provesExecutades);
    }

    private static void provarPacientsIEspecialitats() {
        PacientTrauma trauma = new PacientTrauma("Pau", 66, true, "P001", "braç");
        comprovar(trauma.getTipusPacient() == 2, "El tipus de traumatologia és 2");
        comprovar(trauma.getAlergia(), "Es conserva l'al·lèrgia");
        comprovar(gairebeIgual(trauma.getGrauUrgencia(), 3.3f), "Urgència de traumatologia segons l'edat");
        comprovar("braç".equals(trauma.getZonaLessio()), "Es conserva la zona de la lesió");

        PacientGineco gineco = new PacientGineco("Laia", 30, false, "P002", false, true);
        comprovar(gineco.getTipusPacient() == 3, "El tipus de ginecologia és 3");
        comprovar(gairebeIgual(gineco.getGrauUrgencia(), 2.0f), "La diabetis gestacional suma 0,5");
        PacientGineco primerFill = new PacientGineco("Anna", 30, false, "P003", true, false);
        comprovar(gairebeIgual(primerFill.getGrauUrgencia(), 1.8f), "El primer fill suma 0,3");

        PacientCardio cardio = new PacientCardio("Joan", 50, false, "P004", 22);
        comprovar(cardio.getTipusPacient() == 1, "El tipus de cardiologia és 1");
        comprovar(gairebeIgual(cardio.getGrauUrgencia(), 2.9f), "Cardiologia suma 0,1 per cada 5 minuts complets");
        comprovar(cardio.mesdeminuts(20), "Es detecten més minuts que el llindar");
        comprovar(!cardio.mesdeminuts(22), "El llindar de minuts és estricte");

        PacientAltres altres = new PacientAltres("Marta", 17, false, "P005", "dolor abdominal");
        comprovar(altres.getTipusPacient() == 4, "El tipus d'altres és 4");
        comprovar(gairebeIgual(altres.getGrauUrgencia(), 0.85f), "Urgència bàsica segons l'edat");
        comprovar("dolor abdominal".equals(altres.InfoAltres()), "Es conserva la informació addicional");
    }

    private static void provarGrauUrgenciaLimitat() {
        PacientTrauma pacientGran = new PacientTrauma("Joan", 120, false, "P006", "cama");
        comprovar(gairebeIgual(pacientGran.getGrauUrgencia(), 5.0f), "El grau d'urgència no supera 5");

        PacientAltres pacient = new PacientAltres("Nil", 20, false, "P007", "febre");
        pacient.setGrauUrgencia(-1.0f);
        comprovar(gairebeIgual(pacient.getGrauUrgencia(), 0.0f), "El grau d'urgència no baixa de 0");
    }

    private static void provarIncrementUrgencia() {
        PacientAltres pacient = new PacientAltres("Berta", 40, false, "P008", "mareig");
        pacient.augmentarGrauUrgencia(0.5f);
        comprovar(gairebeIgual(pacient.getGrauUrgencia(), 2.5f), "S'incrementa el grau d'urgència");
        pacient.augmentarGrauUrgencia(4.0f);
        comprovar(gairebeIgual(pacient.getGrauUrgencia(), 5.0f), "L'increment queda limitat a 5");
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
                "Cada pacient queda desat en un bloc separat");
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
