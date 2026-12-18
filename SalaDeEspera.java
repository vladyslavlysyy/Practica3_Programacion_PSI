import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;


/**
 * Gestiona els pacients de la sala d'espera, les seves consultes i les dades desades.
 */
public class SalaDeEspera {
    private Pacientfixed[] pacients;
    private int nElem;
    private final int MAX = 30;

    /**
     * Constructor que inicialitza la sala d'espera amb capacitat màxima de 30 pacients.
     */
    public SalaDeEspera() {
        this.pacients = new Pacientfixed[MAX];
        this.nElem = 0;
    }

    /**
     * Retorna el nombre actual de pacients a la sala.
     * @return Nombre d'elements actius
     */
    public int getNElem(){
        return nElem;
    }

    /**
     * Incrementa el grau d'urgència de tots els pacients de la sala.
     *
     * @param increment quantitat que s'afegeix al grau d'urgència
     */
    public void incrementarGrauUrgencia(float increment) {
        for (int i = 0; i < nElem; i++) {
            pacients[i].augmentarGrauUrgencia(increment);
        }
    }

     /**
     * Retorna el pacient situat a la posició indicada si és vàlida.
     * @param i Índex del pacient dins la sala
     * @return Instància de Pacientfixed o null si l'índex està fora de rang
     */
    public Pacientfixed getPacient(int i) {
        if (i >= 0 && i < nElem) {
            return pacients[i];
        }
        return null;
    }

    /**
     * Afegeix un pacient a la sala d'espera si hi ha espai disponible.
     * @param p Pacient a afegir
     * @throws SalaPlena Si la sala ja ha arribat al màxim de pacients
     */
    public void afegir(Pacientfixed p) throws SalaPlena{
        if (p == null) {
            throw new IllegalArgumentException("No es pot afegir un pacient null.");
        }
        if(nElem < pacients.length){
            pacients[nElem] = p;
            nElem ++;
        }else{ 
            throw new SalaPlena(p);
        }
    }

    /**
     * Compta quants pacients hi ha d'una especialitat determinada.
     * @param esp Nom de l'especialitat
     * @return Nombre de pacients d'aquella especialitat
     */
    public int pacientsXespecialitat(String esp){
        int num = 0;
            for(int i = 0; i < nElem; i++){
                if(esEspecialitat(pacients[i], esp)){
                    num = num + 1;
                }
            }
        return num;
    }

    /**
     * Assigna un nou grau d'urgència al pacient amb l'identificador indicat.
     * @param codiPacient Identificador del pacient
     * @param nouGrau Nou grau d'urgència a assignar
     */
    public void assignarGrauPacient(String codiPacient, float nouGrau){
        for(int i = 0; i<nElem;i++){
            if(pacients[i].getCodiPacient().equalsIgnoreCase(codiPacient)){
                pacients[i].setGrauUrgencia(nouGrau);
            }
        }
    }

    /**
     * Retorna el grau d'urgència més alt dins d'una especialitat concreta.
     * @param especialitat Nom de l'especialitat a consultar
     * @return Grau d'urgència màxim trobat o 0f si no n'hi ha
     */
    public float grauMaxEsp(String especialitat){
        float maxGrau = 0f;
        boolean trobat = false;

        for (int i = 0; i < nElem; i++) {
            if (pacients[i] != null && esEspecialitat(pacients[i], especialitat)) {
                if (!trobat || pacients[i].getGrauUrgencia() > maxGrau) {
                    maxGrau = pacients[i].getGrauUrgencia();
                    trobat = true;
                }
            }
        }

        return maxGrau;
    }

    /**
     * Comprova l'especialitat comparant el codi numèric del pacient.
     * @param pacient Pacient que es vol comprovar
     * @param especialitat Nom de l'especialitat
     * @return true si el pacient pertany a l'especialitat indicada
     */
    private boolean esEspecialitat(Pacientfixed pacient, String especialitat) {
        if (especialitat == null) {
            return false;
        }

        int tipus;
        if (especialitat.equalsIgnoreCase("Cardiologia")) {
            tipus = 1;
        } else if (especialitat.equalsIgnoreCase("Traumatologia")) {
            tipus = 2;
        } else if (especialitat.equalsIgnoreCase("Ginecologia")) {
            tipus = 3;
        } else if (especialitat.equalsIgnoreCase("Altres")) {
            tipus = 4;
        } else {
            return false;
        }
        return pacient.getTipusPacient() == tipus;
    }

    /**
     * Compta el nombre total de pacients amb al·lèrgia a la sala.
     * @return Nombre de pacients al·lèrgics
     */
    public int totalAlergics(){
        int cont = 0;
        for(int i = 0; i<nElem;i++){
            if (pacients[i] != null && pacients[i].getAlergia()) {
                cont++;
            }
        }
        return cont;
    }

    /**
     * Compta el nombre de pacients amb diabetis a la sala.
     * @return Nombre de pacients amb diabetis
     */
    public int donesDiabetes(){
        int cont = 0;
        for(int i = 0; i<nElem;i++){
            if (pacients[i] instanceof PacientGineco
                    && ((PacientGineco) pacients[i]).getDiabetis()) {
                cont++;
            }
        }
        return cont;
    }

     /**
     * Compta els pacients de Cardiologia que porten més minuts dels indicats des de l'inici.
     * @param minuts Llindar de minuts
     * @return Nombre de pacients de Cardiologia que superen el llindar
     */
    public int pacientsCardioXminuts(int minuts){
        int cont = 0;
        for(int i = 0; i<nElem;i++){
            if (pacients[i] instanceof PacientCardio
                    && ((PacientCardio) pacients[i]).getMinutsdesdeInici() > minuts) {
                cont++;
            }
        }
        return cont;
    }

    /**
     * Troba la posició del pacient amb grau d'urgència més alt dins la sala.
     * @return Índex del pacient més urgent
     * @throws SalaBuida Si no hi ha pacients a la sala
     */
    public int posPacientMesUrgentSala() throws SalaBuida{
        float mesUrgent = -1f;
        int pos = -1;

        if (nElem == 0) {
            throw new SalaBuida();
        }
        for(int i = 0; i<nElem;i++){
            if(pacients[i].getGrauUrgencia() > mesUrgent){
                mesUrgent = pacients[i].getGrauUrgencia();
                pos = i;
            }
        }
        return pos;
    }

    /**
     * Extreu i elimina de la sala el pacient amb major grau d'urgència.
     * @return El pacient més urgent que ha estat atès
     * @throws SalaBuida Si la sala està buida
     */
    public Pacientfixed treurePacientMesUrgent() throws SalaBuida{
        int pos = posPacientMesUrgentSala();
        Pacientfixed ates = pacients[pos];

        for (int i = pos; i < nElem - 1; i++) {
            pacients[i] = pacients[i + 1];
        }
        pacients[nElem - 1] = null;
        nElem--;

        return ates;
    }

    /**
     * Guarda els pacients indicats en el fitxer serialitzat pacientSalaEspera.ser.
     * @param p Array de pacients a guardar
     * @param nElem Nombre d'elements vàlids a escriure
     * @throws IOException Si no es poden escriure els objectes al fitxer
     */
    public static void storeData(Pacientfixed[] p, int nElem) throws IOException {
        if (p == null || nElem < 0 || nElem > p.length) {
            throw new IllegalArgumentException("La llista o el nombre de pacients no és vàlid.");
        }
        for (int i = 0; i < nElem; i++) {
            if (p[i] == null) {
                throw new IllegalArgumentException("La llista conté un pacient null.");
            }
        }

        try (ObjectOutputStream outputFile =
                     new ObjectOutputStream(new FileOutputStream("pacientSalaEspera.ser"))) {
            outputFile.writeInt(nElem);
            for (int i = 0; i < nElem; i++) {
                outputFile.writeObject(p[i]);
            }
        }
    }

    /**
     * Carrega pacients des del fitxer serialitzat pacientSalaEspera.ser dins l'array rebut.
     * @param list Array on es guardaran els pacients recuperats
     * @return Nombre de pacients recuperats
     * @throws IOException Si no es pot llegir el fitxer o el seu contingut no és vàlid
     * @throws ClassNotFoundException Si no es troba la classe d'un objecte serialitzat
     */
    public static int readData(Pacientfixed[] list) throws IOException, ClassNotFoundException {
        if (list == null) {
            throw new IllegalArgumentException("La llista on es carreguen els pacients no pot ser null.");
        }

        try (ObjectInputStream inputFile =
                     new ObjectInputStream(new FileInputStream("pacientSalaEspera.ser"))) {
            int nElem = inputFile.readInt();
            if (nElem < 0 || nElem > list.length) {
                throw new IOException("El nombre de pacients del fitxer no cap a la llista.");
            }

            for (int i = 0; i < nElem; i++) {
                Object pacient = inputFile.readObject();
                if (!(pacient instanceof Pacientfixed)) {
                    throw new IOException("El fitxer conté un objecte que no és un pacient.");
                }
                list[i] = (Pacientfixed) pacient;
            }
            for (int i = nElem; i < list.length; i++) {
                list[i] = null;
            }
            return nElem;
        }
        catch (IOException e) {
            throw new IOException("Error en llegir el fitxer pacientSalaEspera.ser: " + e.getMessage(), e);
        } catch (ClassNotFoundException e) {
            throw new ClassNotFoundException("No s'ha trobat la classe d'un objecte serialitzat: " + e.getMessage(), e);
        }
    }

    /**
     * Desa l'estat actual de la sala al fitxer serialitzat.
     *
     * @throws IOException si no es poden desar les dades
     */
    public void guardarDades() throws IOException {
        storeData(pacients, nElem);
    }

    /**
     * Carrega el fitxer serialitzat dins la sala i actualitza el nombre de pacients.
     *
     * @throws IOException si no es pot llegir el fitxer o les dades no són vàlides
     * @throws ClassNotFoundException si no es troba la classe d'un pacient serialitzat
     */
    public void carregarDades() throws IOException, ClassNotFoundException {
        nElem = readData(pacients);
    }

    /**
     * Carrega pacients des d'un fitxer de text delimitat per punt i coma i els afegeix a la sala.
     * @param nomArxiu Nom o ruta del fitxer de text de prova
     * @throws SalaPlena Si s'intenta superar la capacitat màxima de la sala
     */
    public void carregarPacientsProva(String nomArxiu) throws SalaPlena {
        int carregats = 0;

        try (Scanner f = new Scanner(new File(nomArxiu))) {
            while (f.hasNextLine()) {
                String linia = f.nextLine().trim();
                if (linia.isEmpty()) {
                    continue;
                }

                String[] dades = linia.split(";");
                if (dades.length < 6) {
                    System.out.println("Línia no vàlida: " + linia);
                    continue;
                }

                String nom = dades[0].trim();
                int edat = Integer.parseInt(dades[1].trim());
                String valorAlergia = dades[2].trim();
                if (!valorAlergia.equalsIgnoreCase("true")
                        && !valorAlergia.equalsIgnoreCase("false")) {
                    System.out.println("Valor d'al·lèrgia no vàlid: " + linia);
                    continue;
                }
                boolean alergia = Boolean.parseBoolean(valorAlergia);
                String id = dades[3].trim();
                String especialitat = dades[4].trim();

                Pacientfixed p = null;

                switch (especialitat) {
                    case "Cardiologia": {
                        int minuts = Integer.parseInt(dades[5].trim());
                        p = new PacientCardio(nom, edat, alergia, id, minuts);
                        break;
                    }
                    case "Traumatologia": {
                        String zona = dades[5].trim();
                        p = new PacientTrauma(nom, edat, alergia, id, zona);
                        break;
                    }
                    case "Ginecologia": {
                        if (dades.length < 7) {
                            System.out.println("Falten camps a Ginecologia: " + linia);
                            continue;
                        }
                        boolean primerFill = Boolean.parseBoolean(dades[5].trim());
                        boolean diabetis = Boolean.parseBoolean(dades[6].trim());
                        p = new PacientGineco(nom, edat, alergia, id, primerFill, diabetis);
                        break;
                    }
                    case "Altres": {
                        String info = dades[5].trim();
                        p = new PacientAltres(nom, edat, alergia, id, info);
                        break;
                    }
                    default:
                        System.out.println("Especialitat desconeguda: " + especialitat);
                        continue;
                }

                afegir(p);
                carregats++;
            }

            if (carregats > 0) {
                System.out.println("S'ha carregat correctament el fitxer (" + carregats + " pacients afegits).");
            }
        } catch (IOException e) {
            System.out.println("Error en obrir o llegir el fitxer '" + nomArxiu + "': " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error de format numèric en el fitxer: " + e.getMessage());
        }
    }

     /**
     * Retorna una representació en cadena de text dels pacients de la sala.
     * @return Text amb l'estat i els pacients de la sala d'espera
     */
    @Override
    public String toString(){
        StringBuilder res = new StringBuilder();
        if (nElem == 0) {
            res.append("Hi ha 0 pacients a la sala d'espera.");
        }else{
            for(int i = 0; i<nElem;i++){
                res.append("Pacient ").append(i + 1).append(":\n");
                res.append(pacients[i]).append("\n\n");
            }
            
        }
            return res.toString();

    }

    /**
     * Desa els pacients actuals de la sala al fitxer serialitzat.
     *
     * @throws IOException si no es poden escriure les dades al fitxer
     */
    public void guardarPacients() throws IOException {
        storeData(pacients, nElem);
    }
}