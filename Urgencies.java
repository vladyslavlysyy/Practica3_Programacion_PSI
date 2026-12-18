import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Urgencies {

    public static void main(String[] args){
        Scanner teclat = new Scanner(System.in);
        int opc;
        SalaDeEspera sala = new SalaDeEspera();
        int nPacients = 0;
        Pacientfixed[] pacients = new Pacientfixed[30];
        

        do {
            Menu(); //Podriem ficar ho en funcions, Refactor
            try {
                opc = teclat.nextInt();
                teclat.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Has d'introduir un numero d'opcio!");
                teclat.nextLine();
                opc = 0;
            }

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
                        nouPacient = new PacientAltres(nom, edat, alergiaMed, id, explicacio);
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
                }catch(ArrayIndexOutOfBoundsException e){
                    System.out.println("\nSense espai a la sala(desde Main)");
                }

            } else if(opc == 2){
                try{
                    if (nPacients == 0) {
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


            } else if(opc == 3){
                try{
                    System.out.println("Punts a augmentar el grau d'urgencia: ");
                    int increment = teclat.nextInt();
                    if(nPacients == 0){
                            throw new SalaBuida();
                    }else{
                        for(int i = 0; i<nPacients;i++){
                            
                            pacients[i].augmentarGrauUrgencia(increment);
                        }
                        System.out.println("S'ha augmentat "+ increment+" punt/s el graus d'urgencia.");
                    }
                }catch(InputMismatchException e){
                    System.out.println("Ha de ser numero!");
                    teclat.nextLine();
                } catch (SalaBuida e) {
                    System.out.println(e.getMessage());
                }

            } else if(opc == 4){
                try {
                    int pos = sala.posPacientMesUrgentSala();
                    Pacientfixed ates = sala.treurePacientMesUrgent();

                    System.out.println("\n--- Pacient mes urgent ates ---");
                    ates.MostrarInfo();
                    ates.guardarPacientFitxer();
                    System.out.println("Dades del pacient guardades a Pacients.txt");

                    for (int i = pos; i < nPacients - 1; i++) {
                        pacients[i] = pacients[i + 1];
                    }
                    pacients[nPacients - 1] = null;
                    nPacients--;
                    } catch (SalaBuida e) {
                        System.out.println(e.getMessage());
                    }
            } else if(opc == 5){
                try{
                    if (nPacients == 0) {
                        throw new SalaBuida();
                    }
                    System.out.println("Guardant dades de la Sala actual al fitxer serialitzat.");
                    for (int i=0;i<nPacients;i++) {
                        System.out.println("Dades pacient "+(i+1)+": "+ pacients[i]);
                    }
                    System.out.println("GUARDANT ....");
                    sala.storeData(pacients, nPacients);
                    System.out.println("RECUPERANT ....\nCarregant dades del fitxer serialitzat");
                    Pacientfixed[] novaLlistaPacients = new Pacientfixed[30];
                    int nRecuperats = sala.readData(novaLlistaPacients);
                    for (int i=0;i<nRecuperats;i++) {
                        System.out.println("Dades pacient carregat "+(i+1)+": "+ novaLlistaPacients[i]);
                    }
                } catch (SalaBuida e) {
                    System.out.println(e.getMessage());
                } catch (IOException | ClassNotFoundException e) {
                    System.out.println("Error en guardar o carregar les dades serialitzades: " + e.getMessage());
                }

                } else if(opc == 6){
                    int abans = sala.getNElem();
                    try {
                        sala.carregarPacientsProva("pacientsProva.txt");
                    } catch (SalaPlena e) {
                        System.out.println(e.getMessage());
                    } finally {
                        int despres = sala.getNElem();
                        for (int i = abans; i < despres; i++) {
                            if (nPacients < pacients.length) {
                                pacients[nPacients] = sala.getPacient(i);
                                nPacients++;
                            } else {
                                throw new IllegalStateException("La llista de pacients no està sincronitzada amb la sala.");
                            }
                        }
                    }
                
            } else if(opc == 7){
                try{
                    if (nPacients == 0) {
                            throw new SalaBuida();
                    } else {
                        for (int i = 0; i < nPacients; i++) {
                            System.out.println("\nPacient " + (i + 1));
                            pacients[i].MostrarInfo();
                        }
                    }
                } catch (SalaBuida e) {
                    System.out.println(e.getMessage());
                }
                

            } else if(opc == 8){
                try{
                    if (nPacients == 0) {
                        throw new SalaBuida();
                    }
                    System.out.println("Numero de pacients d'una certa especialitat.");
                    System.out.println("Especialitat:");
                    String especialitatPacient = teclat.nextLine();
                    System.out.println(sala.pacientsXespecialitat(especialitatPacient));
                } catch (SalaBuida e) { 
                    System.out.println(e.getMessage());
                } catch(InputMismatchException e){
                    System.out.println("Ha de ser numero!");
                    teclat.nextLine();
                }
            
            } else if(opc == 9){
                try{
                    if (nPacients == 0) {
                        throw new SalaBuida();
                    }
                    System.out.println("Quin és el grau d’urgència més alt d’una certa especialitat?");
                    System.out.println("Especialitat:");
                    String esp = teclat.next();
                    System.out.println(sala.grauMaxEsp(esp));
                } catch (SalaBuida e) { 
                    System.out.println(e.getMessage());
                }
                
            } else if(opc == 10){
                try{
                    if (nPacients == 0) {
                        throw new SalaBuida();
                    }
                    System.out.println("Total pacients amb al·lergies");
                    System.out.println("Hi han "+ sala.totalAlergics()+" pacients amb alergia.");
                } catch (SalaBuida e) { 
                    System.out.println(e.getMessage());
                }

            } else if(opc == 11){
                try{
                    if (nPacients == 0) {
                        throw new SalaBuida();
                    }
                    System.out.println("Dones amb diabetis gestacional");
                    System.out.println("Hi han "+ sala.donesDiabetes()+" dones amb diabetis");
                } catch (SalaBuida e) { 
                    System.out.println(e.getMessage());
                }
            } else if(opc == 12){
                try{
                    if (nPacients == 0) {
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
            } else if (opc != 13) {
                System.out.println("Opcio incorrecta");
            }

        } while (opc != 13);
        System.out.println("Final del programa");
        teclat.close();
    }

    /**
     * Mostra per pantalla el menú d'opcions de la sala d'urgències.
     */
    private static void Menu() {
        System.out.println("\nSALA D'ESPERA D'URGENCIES");
        System.out.println("1. Afegir nou pacient");
        System.out.println("2. Assignar grau d'urgencia");
        System.out.println("3. Incrementar grau d'urgencia a tothom");
        System.out.println("4. Atendre pacient més urgent (treure i guardar a fitxer)");
        System.out.println("5. Guardar/carregar dades de la sala (serialitzat)");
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