### 1.- Per que s'atura l'execució al cap d'un temps?
    S'atura perque al final tots els fils queden esperant. Quan les palces disponibles arriben a 0, qualsevol assistent que intenti fer una reserva entrara al while (placesDisponibles == 0) i cridara al wait, dexant-ho adormit dins de ferReserva.
    L'únic que ho podria despertar es un altre fil que cancel·li una reserva amb èxit, perque es l'unic lloc on cridem a notifyAll().

### 2.- Què passaria si en lloc de una probabilitat de 50%-50% fora de 70%(ferReserva)-30%(cancel·lar)? I si foren al revés les probabilitats? -> Mostra la porció de codi modificada i la sortida resultant en cada un dels 2 casos
    Predicció: en 70% pararà mes rapid perque s'omple mes rapid i en el 30% trigarà mes perque es cancela molt mes que reserva 

    Seria la linea del if dins del while de run():
    if(Math.random() < 0.5) --> en comptes de posar 0.5 posariem 0.7 (70%) o 0.3 (30%)

    ```java
    if (Math.random() < 0.7) {
        esdeveniment.ferReserva(this);
    } else {
        esdeveniment.cancelaReserva(this);
    }
    ```
    **Sortida:**

    Assistent-3 ha fet una reserva. Places disponibles: 3
    Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
    Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
    Assistent-4 ha fet una reserva. Places disponibles: 2
    Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
    Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
    Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
    Assistent-1 ha fet una reserva. Places disponibles: 1
    Assistent-7 ha fet una reserva. Places disponibles: 0
    Assistent-9 ha cancel·lat una reserva. Places disponibles: 1
    Assistent-2 ha fet una reserva. Places disponibles: 0
    Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
    Assistent-4 ha cancel·lat una reserva. Places disponibles: 1
    Assistent-3 ha fet una reserva. Places disponibles: 0

    ```java
    if (Math.random() < 0.3) {
        esdeveniment.ferReserva(this);
    } else {
        esdeveniment.cancelaReserva(this);
    }
    ```
    ```
    Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
    Assistent-8 ha cancel·lat una reserva. Places disponibles: 1
    Assistent-9 ha fet una reserva. Places disponibles: 0
    Assistent-9 ha cancel·lat una reserva. Places disponibles: 1
    Assistent-2 ha fet una reserva. Places disponibles: 0
    Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
    Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
    Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
    Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
    ```

    **Resposta:** en el 70 el programa es penja abants perque es reserva molt mes del que es cancel·la, les places s'omplwn de seguida i els assistents van caient molt mes rapid. Com no es cancel·la molt no es crida a notifyAll() aixi que en poc temps els fils es queden esperant

### 3.- Pequè creus que fa falta la llista i no valdria només amb una variable sencera de reserves?

    Perquè la llista no només compta quantes reserves tenim, sino qui les  ha fet. Amb nomes un int no podriem fer la comprovació de que l'assistent esta a la llista per poder incrementar les places disponibles. 
