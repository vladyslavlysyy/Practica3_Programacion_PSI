/**
 * Excepció que indica que s'ha intentat fer una operació amb la sala buida.
 */
public class SalaBuida extends Exception {

    /**
     * Crea l'excepció amb el missatge per defecte per a una sala buida.
     */
    public SalaBuida(){
        super("La sala esta buida");
    }
}
