import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Urgencies {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        int opc;
        SalaDeEspera sala = new SalaDeEspera();

        do {
            Menu();
            opc = teclat.nextInt();
            teclat.nextLine();

            if (opc == 1) {
                
                try {
                    System.out.println("Afegir nou pacient. Num: " + (sala.getNElem() + 1));
                    System.out.println("Nom: ");
                    String nom = teclat.next();
                    //System.out.println("Identificador: ");
                    //int id = teclat.nextInt();
                    System.out.println("Edat: ");
                    int edat = teclat.nextInt();
                    //System.out.println("Categoria: ");
                    //String categoria = teclat.next();
                    System.out.println("Tipus Pacient: ");
                    int categoria = teclat.nextInt();
                    System.out.println("Alergia a algun medicament? ");
                    Boolean alergiaMed = teclat.nextBoolean();
                        /*while(!alergiaMed.equalsIgnoreCase("Si") && !alergiaMed.equalsIgnoreCase("No")){
                            alergiaMed = teclat.next();
                        }*/

                    Pacientfixed nouPacient = new Pacientfixed(nom, edat, alergiaMed, categoria);
                    sala.afegir(nouPacient);

                    System.out.println("Pacient afegit correctament.");
                }catch (SalaPlena e) {
                    System.out.println(e.getMessage());
                    teclat.nextLine();
                }catch (InputMismatchException e){
                    System.out.println("\nL'identificador ha de ser un numero enter");
                    teclat.nextLine();
                }
  
            } else if(opc == 8){
                System.out.println("Pacients:");
                System.out.println(sala.toString());
            } else if (opc != 14) {
                System.out.println("Opcio incorrecte");
            }

        } while (opc != 14);
        System.out.println("Final del programa");
        teclat.close();
    }

    //
    private static void Menu() {
        System.out.println("\n SALA D'ESPERA D'URGENCIES");
        System.out.println("1. Afegir nou pacient");
        System.out.println("2. Assignar grau d'urgencia");
        System.out.println("3. Incrementar grau d'urgencia a tothom");
        System.out.println("4. Atendre pacient més urgent (treure i guardar a fitxer)");
        System.out.println("5. Guardar dades de la sala (serialitzat)");
        System.out.println("6. Carregar dades de la sala (serialitzat)");
        System.out.println("7. Carregar pacients de prova (fitxer)");
        System.out.println("8. Mostrar tots els pacients de la sala");
        System.out.println("9. Consulta: Pacients per especialitat");
        System.out.println("10. Consulta: Urgencia maxima per especialitat");
        System.out.println("11. Consulta: Total pacients amb al·lergies");
        System.out.println("12. Consulta: Total dones amb diabetis gestacional");
        System.out.println("13. Consulta: Pacients cardiologia > X minuts");
        System.out.println("14. Sortir");
        System.out.print("Tria una opcio: ");
    }
}