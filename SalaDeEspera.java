import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;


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
                if(pacients[i].getEsp().equalsIgnoreCase(esp)){
                    num = num + 1;
                }
            }
        return num;
    }

    /**
     * Assigna un nou grau d'urgència al pacient amb l'identificador indicat.
     * @param id Identificador del pacient
     * @param nouGrau Nou grau d'urgència a assignar
     */
    public void assignarGrauPacient(String id, float nouGrau){
        for(int i = 0; i<nElem;i++){
            if(pacients[i].getId().equalsIgnoreCase(id)){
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
            if (pacients[i] != null && pacients[i].getEsp().equalsIgnoreCase(especialitat)) {
                if (!trobat || pacients[i].getGrauUrgencia() > maxGrau) {
                    maxGrau = pacients[i].getGrauUrgencia();
                    trobat = true;
                }
            }
        }

        if (!trobat) {
            System.out.println("L'especialitat no existeix o no hi ha pacients d'aquesta especialitat.");
        }

        return maxGrau;
    }

    /*public String idExisteix(){
        boolean trobat = false;
            if()
        
    }*/

    /**
     * Compta el nombre total de pacients amb al·lèrgia a la sala.
     * @return Nombre de pacients al·lèrgics
     */
    public int totalAlergics(){
        int cont = 0;
        for(int i = 0; i<nElem;i++){
            if(pacients[i] != null){
                if(pacients[i].getAlergia() == true){
                    cont ++;
                }
            }else{
                cont = 0;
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
            if(pacients[i] != null){
                if (pacients[i] != null && pacients[i].teDiabetis()) {
                    cont++;
                }
            }else{
                cont = 0;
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
            if(pacients[i] != null){
                if(pacients[i].getEsp().equalsIgnoreCase("Cardiologia") && pacients[i].getMinutsdesdeInici() > minuts){
                    cont ++;
                }
            }else{
                cont = 0;
            }
        }
        return cont;
    }

    /**
     * Mètode auxiliar per obtenir l'identificador.
     * @return Cadena buida per defecte
     */
    public String exId(){
        return "";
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
     */
    public static void storeData (Pacientfixed[] p, int nElem) {
        ObjectOutputStream outputFile;
        try {
            outputFile = new ObjectOutputStream(new FileOutputStream("pacientSalaEspera.ser"));
            for (int i=0; i < nElem; i++) {
                outputFile.writeObject(p[i]);
            }
            outputFile.close();
        }catch (IOException e) {
        System.out.println("Error en l'arxiu de sortida.");
        }
    }

    /**
     * Carrega pacients des del fitxer serialitzat pacientSalaEspera.ser dins l'array rebut.
     * @param list Array on es guardaran els pacients recuperats
     * @param nElem Nombre d'elements a llegir
     */
    public static void readData (Pacientfixed[] list, int nElem) {
        ObjectInputStream inputFile;
        try {
            inputFile = new ObjectInputStream(new FileInputStream("pacientSalaEspera.ser"));
            for (int i=0; i< nElem; i++) {
            list[i]=(Pacientfixed)inputFile.readObject();
            }
            inputFile.close();
        }catch (IOException e) {
            System.out.println("Error en l'arxiu d'entrada.");
        }catch (ClassNotFoundException e) {
            System.out.println("Error, no es troba la classe Pacientfixed."+e);
        }catch (ClassCastException e){
            System.out.println("Error, el format de l'arxiu no és correcte per la definició actual de la classe Pacientfixed."+e);
        }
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
                boolean alergia = Boolean.parseBoolean(dades[2].trim());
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

                try {
                    afegir(p);
                    carregats++;
                } catch (SalaPlena e) {
                    System.out.println(e.getMessage());
                    break;
                }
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
        String res = "";
        if (nElem == 0) {
            res = "Hi han 0 pacients a la sala d'espera.";
        }else{
            for(int i = 0; i<nElem;i++){
                res += "Pacient "+(i+1)+":\n";
                res += pacients[i].toString() + "\n";
            }
            
        }
            return res;
        

    }
}