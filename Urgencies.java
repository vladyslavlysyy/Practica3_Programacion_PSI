import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Aplicació de consola per gestionar els pacients de la sala d'urgències.
 */
public class Urgencies {

    /**
     * Inicia el programa, mostra el menú i executa l'opció seleccionada
     * fins que l'usuari tria sortir.
     *
     * @param args arguments de la línia d'ordres, no utilitzats
     */
    public static void main(String[] args){
        Scanner teclat = new Scanner(System.in);
        int opc;
        SalaDeEspera sala = new SalaDeEspera();

        do {
            Menu();
            try {
                opc = teclat.nextInt();
                teclat.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Has d'introduir un numero d'opcio!");
                teclat.nextLine();
                opc = 0;
            }

            if (opc == 1) {
<<<<<<< HEAD
                Opcio1(teclat, sala);

=======
                nPacients = Opcio1(teclat, sala, nPacients, pacients);
>>>>>>> 1089b3412bc0e5f65c8ceb5b0c76fd85947c717e
            } else if(opc == 2){
                Opcio2(teclat, sala);

            } else if(opc == 3){
                Opcio3(teclat, sala);

            } else if(opc == 4){
<<<<<<< HEAD
                Opcio4(sala);
=======
                nPacients = Opcio4(sala, nPacients, pacients);
>>>>>>> 1089b3412bc0e5f65c8ceb5b0c76fd85947c717e

            } else if(opc == 5){
                Opcio5(teclat, sala);

            } else if(opc == 6){
<<<<<<< HEAD
                Opcio6(sala);
                
=======
                nPacients = Opcio6(sala, nPacients, pacients);                
>>>>>>> 1089b3412bc0e5f65c8ceb5b0c76fd85947c717e
            } else if(opc == 7){
                Opcio7(sala);
                
            } else if(opc == 8){
                Opcio8(teclat, sala);
            
            } else if(opc == 9){
                Opcio9(teclat, sala);
                
            } else if(opc == 10){
                Opcio10(sala);

            } else if(opc == 11){
                Opcio11(sala);

            } else if(opc == 12){
                Opcio12(teclat, sala);

            } else if (opc != 13) {
                System.out.println("Opcio incorrecta");
            }

        } while (opc != 13);
        System.out.println("Final del programa");
        teclat.close();
    }

<<<<<<< HEAD
    /**
     * Demana les dades d'un pacient i l'afegeix a la sala amb la seva categoria.
     *
     * @param teclat lector d'entrada de l'usuari
     * @param sala sala on s'afegeix el pacient
     */
    private static void Opcio1(Scanner teclat, SalaDeEspera sala) {
=======
    private static int Opcio1(Scanner teclat, SalaDeEspera sala, int nPacients, Pacientfixed[] pacients) {
>>>>>>> 1089b3412bc0e5f65c8ceb5b0c76fd85947c717e
        try {
            System.out.println("Afegir nou pacient. Num: " + (sala.getNElem() + 1));
            System.out.println("Nom: ");
            String nom = teclat.next();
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
                nouPacient = new PacientAltres(nom, edat, alergiaMed, id, explicacio);
            }

            sala.afegir(nouPacient);
            System.out.println("Pacient afegit correctament.");
           
            

        }catch (SalaPlena e) {
            System.out.println(e.getMessage());
            teclat.nextLine();
        }catch (InputMismatchException e){
            System.out.println("\nL'edat ha de ser un numero!");
            teclat.nextLine();
        }
        return nPacients;
    }

    /**
     * Demana un grau d'urgència i l'assigna al pacient indicat pel seu identificador.
     *
     * @param teclat lector d'entrada de l'usuari
     * @param sala sala on es troba el pacient
     */
    private static void Opcio2(Scanner teclat, SalaDeEspera sala) {
        try{
            if (sala.getNElem() == 0) {
                throw new SalaBuida();
            }
            System.out.println("Asignar grau d'urgencia:");
            float nouGrau = teclat.nextFloat();
            if(nouGrau > 5f){
                nouGrau = 5f;
            }
            System.out.println("Id (a assignar):");
            String id = teclat.next();
            sala.assignarGrauPacient(id, nouGrau);
        } catch (SalaBuida e) {
            System.out.println(e.getMessage());    
        }catch (InputMismatchException e){
            System.out.println("Ha de ser numero!");
            teclat.nextLine();
        }
    }

    /**
     * Demana quants punts cal afegir al grau d'urgència de tots els pacients.
     *
     * @param teclat lector d'entrada de l'usuari
     * @param sala sala amb els pacients que s'actualitzaran
     */
    private static void Opcio3(Scanner teclat, SalaDeEspera sala) {
        try{
            System.out.println("Punts a augmentar el grau d'urgencia: ");
            int increment = teclat.nextInt();
            if(sala.getNElem() == 0){
                    throw new SalaBuida();
            }else{
                sala.incrementarGrauUrgencia(increment);
                System.out.println("S'ha augmentat "+ increment+" punt/s el graus d'urgencia.");
            }
        }catch(InputMismatchException e){
            System.out.println("Ha de ser numero!");
            teclat.nextLine();
        } catch (SalaBuida e) {
            System.out.println(e.getMessage());
        }
    }

<<<<<<< HEAD
    /**
     * Atén el pacient més urgent, el mostra i desa les seves dades en un fitxer.
     *
     * @param sala sala d'on s'extreu el pacient més urgent
     */
    private static void Opcio4(SalaDeEspera sala) {
=======
    private static int Opcio4(SalaDeEspera sala, int nPacients, Pacientfixed[] pacients) {
>>>>>>> 1089b3412bc0e5f65c8ceb5b0c76fd85947c717e
        try {
            Pacientfixed ates = sala.treurePacientMesUrgent();

            System.out.println("\n--- Pacient mes urgent ates ---");
            ates.MostrarInfo();
            ates.guardarPacientFitxer();
            System.out.println("Dades del pacient guardades a Pacients.txt");

            } catch (SalaBuida e) {
                System.out.println(e.getMessage());
            }
            return nPacients;
    }

    /**
     * Demana si es vol desar la sala en un fitxer serialitzat o carregar-la.
     *
     * @param teclat lector d'entrada de l'usuari
     * @param sala sala que es desa o on es carreguen les dades
     */
    private static void Opcio5(Scanner teclat, SalaDeEspera sala) {
        System.out.println("1. Guardar la sala al fitxer");
        System.out.println("2. Carregar la sala des del fitxer");
        System.out.print("Tria una opcio: ");

        try {
            int accio = teclat.nextInt();
            teclat.nextLine();

            if (accio == 1) {
                sala.guardarDades();
                System.out.println("S'han guardat " + sala.getNElem()
                        + " pacients al fitxer serialitzat.");
            } else if (accio == 2) {
                sala.carregarDades();
                System.out.println("S'han carregat " + sala.getNElem()
                        + " pacients del fitxer serialitzat.");
            } else {
                System.out.println("Opcio incorrecta.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Has d'introduir 1 per guardar o 2 per carregar.");
            teclat.nextLine();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error en guardar o carregar les dades serialitzades: "
                    + e.getMessage());
        }
    }

<<<<<<< HEAD
    /**
     * Carrega a la sala els pacients del fitxer de dades de prova.
     *
     * @param sala sala on s'afegeixen els pacients llegits
     */
    private static void Opcio6(SalaDeEspera sala) {
=======
    private static int Opcio6(SalaDeEspera sala, int nPacients, Pacientfixed[] pacients) {
        int abans = sala.getNElem();
>>>>>>> 1089b3412bc0e5f65c8ceb5b0c76fd85947c717e
        try {
            sala.carregarPacientsProva("pacientsProva.txt");
        } catch (SalaPlena e) {
            System.out.println(e.getMessage());
        }
        return nPacients;
    }

    /**
     * Demana un llindar de minuts i mostra quants pacients de cardiologia el superen.
     *
     * @param teclat lector d'entrada de l'usuari
     * @param sala sala on es fa la consulta
     */
    private static void Opcio12(Scanner teclat, SalaDeEspera sala) {
        try{
            if (sala.getNElem() == 0) {
                throw new SalaBuida();
            }
            System.out.println("Minuts desde l'inici dels simptomes");
            int min = teclat.nextInt();
            System.out.println("Hi han "+ sala.pacientsCardioXminuts(min)+" pacients que han arribat amb més de "+min+" minuts des de l'inici dels símptomes");
        } catch (SalaBuida e) { 
            System.out.println(e.getMessage());
        }catch(InputMismatchException e){
            System.out.println("Ha de ser numero!");
            teclat.nextLine();
        }
    }

    /**
     * Mostra quantes pacients tenen diabetis gestacional.
     *
     * @param sala sala on es fa la consulta
     */
    private static void Opcio11(SalaDeEspera sala) {
        try{
            if (sala.getNElem() == 0) {
                throw new SalaBuida();
            }
            System.out.println("Dones amb diabetis gestacional");
            System.out.println("Hi han "+ sala.donesDiabetes()+" dones amb diabetis");
        } catch (SalaBuida e) { 
            System.out.println(e.getMessage());
        }
    }

    /**
     * Mostra quants pacients de la sala tenen al·lèrgies.
     *
     * @param sala sala on es fa la consulta
     */
    private static void Opcio10(SalaDeEspera sala) {
        try{
            if (sala.getNElem() == 0) {
                throw new SalaBuida();
            }
            System.out.println("Total pacients amb al·lergies");
            System.out.println("Hi han "+ sala.totalAlergics()+" pacients amb alergia.");
        } catch (SalaBuida e) { 
            System.out.println(e.getMessage());
        }
    }

    /**
     * Demana una especialitat i mostra el grau d'urgència màxim dels seus pacients.
     *
     * @param teclat lector d'entrada de l'usuari
     * @param sala sala on es fa la consulta
     */
    private static void Opcio9(Scanner teclat, SalaDeEspera sala) {
        try{
            if (sala.getNElem() == 0) {
                throw new SalaBuida();
            }
            System.out.println("Quin es el grau d’urgencia més alt d'una certa especialitat?");
            System.out.println("Especialitat:");
            String esp = teclat.next();
            System.out.println(sala.grauMaxEsp(esp));
        } catch (SalaBuida e) { 
            System.out.println(e.getMessage());
        }
    }

    /**
     * Demana una especialitat i mostra quants pacients hi ha d'aquesta categoria.
     *
     * @param teclat lector d'entrada de l'usuari
     * @param sala sala on es fa la consulta
     */
    private static void Opcio8(Scanner teclat, SalaDeEspera sala) {
        try{
            if (sala.getNElem() == 0) {
                throw new SalaBuida();
            }
            System.out.println("Numero de pacients d'una certa especialitat.");
            System.out.println("Especialitat:");
            String especialitatPacient = teclat.nextLine();
            System.out.println("Hi han " +sala.pacientsXespecialitat(especialitatPacient) +" pacients de "+especialitatPacient);
        } catch (SalaBuida e) { 
            System.out.println(e.getMessage());
        } catch(InputMismatchException e){
            System.out.println("Ha de ser numero!");
            teclat.nextLine();
        }
    }

    /**
     * Mostra la representació textual de tots els pacients de la sala.
     *
     * @param sala sala que es mostrarà
     */
    private static void Opcio7(SalaDeEspera sala) {
        System.out.println(sala);
    }

    /**
     * Mostra per pantalla el menú d'opcions de la sala d'urgències.
     */
    private static void Menu() {
        System.out.println("\nSALA D'ESPERA D'URGENCIES");
        System.out.println("1. Afegir nou pacient");
        System.out.println("2. Assignar grau d'urgencia");
        System.out.println("3. Incrementar grau d'urgencia a tothom");
        System.out.println("4. Atendre pacient més urgent (treure (de la llista) i guardar a fitxer)");
        System.out.println("5. Guardar o carregar dades de la sala (serialitzat)");
        System.out.println("6. Carregar pacients de prova (fitxer)");
        System.out.println("7. Mostrar tots els pacients de la sala");
        System.out.println("8. Consulta: Pacients per especialitat");
        System.out.println("9. Consulta: Urgencia maxima per especialitat");
        System.out.println("10. Consulta: Total pacients amb al·lergies");
        System.out.println("11. Consulta: Total dones amb diabetis gestacional");
        System.out.println("12. Consulta: Pacients cardiologia > X minuts");
        System.out.println("13. Sortir");
        System.out.print("Tria una opcio: ");
    }
}