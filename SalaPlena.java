/**
     * Constructor de l'excepció SalaPlena.
     * @param p Pacient que no s'ha pogut afegir per falta d'espai
     */
    public class SalaPlena extends Exception {
    public SalaPlena(Pacientfixed p){
        super("La sala es plena (30), no caben mes pacients");
    }
}