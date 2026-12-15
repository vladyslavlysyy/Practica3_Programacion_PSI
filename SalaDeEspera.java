import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SalaDeEspera {
    private Pacientfixed[] pacients;
    private int nElem;
    private final int MAX = 30;

    //Constructor mida
    public SalaDeEspera() {
        this.pacients = new Pacientfixed[MAX];
        this.nElem = 0;
    }

    public int getNElem(){
        return nElem;
    }

    //afegir
    public void afegir(Pacientfixed p) throws SalaPlena{
        if(nElem < pacients.length){
            pacients[nElem] = p;
            nElem ++;
        }else{ 
            throw new SalaPlena(p);
        }
    }

    public int pacientsXespecialitat(String esp){
        int num = 0;
            for(int i = 0; i < nElem; i++){
                if(pacients[i].getEsp().equalsIgnoreCase(esp)){
                    num = num + 1;
                }
            }
        return num;
    }

    public void assignarGrauPacient(String id, float nouGrau){
        for(int i = 0; i<nElem;i++){
            if(pacients[i].getId().equalsIgnoreCase(id)){
                pacients[i].setGrauUrgencia(nouGrau);
            }
        }
    }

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

    public String exId(){
        return "";
    }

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

    //toString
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