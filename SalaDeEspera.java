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
        }
        else throw new SalaPlena(p);
    }


    //toString
    public String toString(){
        String res = "";
        if (nElem == 0) {
            res = "Hi han 0 pacients a la sala d'espera.";
        }else{
            res = "";
        }
            return res;
        

    }
}