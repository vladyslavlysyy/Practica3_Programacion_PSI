public class SalaPlena extends Exception {
    public SalaPlena(Pacientfixed p){
        super("La sala es plena (30), no caben mes pacients");
    }
}
