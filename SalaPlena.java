/**
 * Excepció que indica que la sala d'espera no té espai per afegir un pacient.
 */
public class SalaPlena extends Exception {

    /**
     * Crea l'excepció que es produeix quan s'intenta afegir un pacient a una sala plena.
     *
     * @param p pacient que no s'ha pogut afegir per falta d'espai
     */
    public SalaPlena(Pacientfixed p){
        super("La sala es plena (30), no caben mes pacients");
    }
}