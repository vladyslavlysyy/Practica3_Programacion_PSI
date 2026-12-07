import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Urgencies {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        int opc;
        SalaDeEspera sala = new SalaDeEspera();
        int nPacients = 0;
        Pacientfixed[] pacients = new Pacientfixed[30];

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
                    System.out.println("Alergia a algun medicament? ");
                    Boolean alergiaMed = teclat.nextBoolean();
                    System.out.println("Identificador: ");
                    String id = teclat.next();
                    
                    System.out.println("Categoria: ");
                    String categoria = teclat.next();

                    while (!categoria.equalsIgnoreCase("Cardiologia") && !categoria.equalsIgnoreCase("Traumatologia") && !categoria.equalsIgnoreCase("Ginecologia") && !categoria.equalsIgnoreCase("Altres")){
                        System.out.println("Categoria: ");
                        categoria = teclat.next();
                    }

                    Pacientfixed nouPacient = null;

                    if(categoria.equalsIgnoreCase("Cardiologia")){
                        System.out.println("Minuts desde l'inici dels simptomes: ");
                        int minutsIniSimp = teclat.nextInt();
                        nouPacient = new PacientCardio(nom, edat, alergiaMed, id, minutsIniSimp);
                    }else if(categoria.equalsIgnoreCase("Traumatologia")){
                        System.out.println("Zona cos lessió: ");
                        teclat.nextLine();
                        String zonaLessio = teclat.nextLine();
                        nouPacient = new PacientTrauma(nom, edat, alergiaMed, id, zonaLessio);
                    }else if(categoria.equalsIgnoreCase("Ginecologia")){
                        System.out.println("Es el primer fill: (posar 'true' o 'false') ");
                        Boolean primerFill = teclat.nextBoolean();
                        System.out.println("Tens diabetis: ");
                        Boolean diabetis = teclat.nextBoolean();
                        nouPacient = new PacientGineco(nom, edat, alergiaMed, id, primerFill, diabetis);
                    }else if(categoria.equalsIgnoreCase("Altres")){
                        System.out.println("Motius: ");
                        teclat.nextLine();
                        String explicacio = teclat.nextLine();
                        //nouPacient = new PacientAltres(nom, edat, alergiaMed, id, explicacio);
                    }

                    pacients[nPacients] = nouPacient;
                    sala.afegir(nouPacient);
                    nPacients = nPacients + 1;
                    System.out.println("Pacient afegit correctament.");

                }catch (SalaPlena e) {
                    System.out.println(e.getMessage());
                    teclat.nextLine();
                }catch (InputMismatchException e){
                    System.out.println("\nL'edat ha de ser un numero!");
                    teclat.nextLine();
                }
            
            } else if(opc == 3){
                System.out.println("Punts a augmentar el grau d'urgencia: ");
                int increment = teclat.nextInt();
                for(int i = 0; i<nPacients;i++){
                    pacients[i].augmentarGrauUrgencia(increment);
                }
                System.out.println("S'ha augmentat "+ increment+" punt/s el graus d'urgencia.");

            } else if(opc == 8){
                if (nPacients == 0) {
                    System.out.println("Hi han 0 pacients a la sala d'espera.");
                } else {
                    for (int i = 0; i < nPacients; i++) {
                        System.out.println("\nPacient " + (i + 1));
                        pacients[i].MostrarInfo();
                    }
                }
            } else if(opc == 9){
                System.out.println("Numero de pacients d'una certa especialitat:");
                String especialitatPacient = teclat.nextLine();
                System.out.println(sala.pacientsXespecialitat(especialitatPacient));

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