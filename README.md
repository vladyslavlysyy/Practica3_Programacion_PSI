He arreglat el codi base, aquesta es la base, 
la classe pare "pacientfixed" abstracta i les 3 filles dels pacients respectius.

L'unica funcio de moment es la de calcular grau d'urgencia, que la defineixo a la classe abstracta pare i faig un override per al cas de Cardiologia i ginecologia 
que es calcula de forma diferent.

(2n edit)
Ara per a acabar he afegit tots els metodes de la informacio del pacient (mostra les seves dades) i el lloc per a la funcio de puijar les dades del pacient al fitxer en un futur. A mes a mes he ficat una funcio a cardiologia que te retorna un boolea si han passat x minuts fins linici (per a facilitar un dels metodes futurs del main).

I diria que ja estaria mes o menys, faltaria lo de tractar excepcions i errors apart dels fitxer pero mes endavant. 
De la forma que jo ho veig la majoria del codi tindria que estar en la classe de la sala de urgencies (la del main) amb totes les funcions que hi demana, el qual es molt mes del que hi he fet jo, hi parlare en Marc per a ajudar-li a completar-ho que sino em dona pena pobret. 😭

## Proves bàsiques

`ProvesBasicas.java` comprova els quatre tipus de pacient, els càlculs d'urgència,
els increments i el desament de les dades de cada especialitat. Les proves generen
el fitxer `Pacients.txt` (i el tornen a generar en cada execució). Per executar-les
des del directori del projecte:

```text
javac Pacientfixed.java PacientTrauma.java PacientGineco.java PacientCardio.java PacientAltres.java SalaPlena.java SalaDeEspera.java ProvesBasicas.java
java ProvesBasicas
```

`PacientsProva.txt` conté exemples d'entrada en format delimitat per punt i coma.
La càrrega d'aquest fitxer des del menú encara no està implementada.
