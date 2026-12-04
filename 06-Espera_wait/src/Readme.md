# Activitat 06: Espera wait

## Preguntes teòriques

### 1. Per què s'atura l'execució al cap d'un temps?

Perquè al final tots els fils es queden dins del `wait()` i ningú fa el `notifyAll()`.

`ferReserva` no comprova si l'assistent ja té una reserva, així que un mateix assistent en pot fer més d'una:

```java
while (placesDisponibles == 0) {
    wait(); 
}
assistents.add(assistent); 
```

Quan les places són a 0, els que tenen reserva també acaben cridant `ferReserva` i es queden esperant. Com que només ells podrien cancel·lar i fer `notifyAll()`, el programa es queda penjat amb `Places disponibles: 0`.

### 2. 70 %-30 % i 30 %-70 %

Només canvio la probabilitat a `Assistent`:

```java
private final double probabilitatReserva = 0.7; 

if (random.nextDouble() < probabilitatReserva) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

**70 % reserva:** s'omple de seguida i es bloqueja molt ràpid (a mi només m'han sortit 9 línies).

```
Assistent-0 ha fet una reserva. Places disponibles: 4
Assistent-9 ha fet una reserva. Places disponibles: 3
Assistent-7 ha fet una reserva. Places disponibles: 2
Assistent-6 ha fet una reserva. Places disponibles: 1
Assistent-5 ha fet una reserva. Places disponibles: 0
Assistent-7 ha cancel·lat una reserva. Places disponibles: 1
Assistent-2 ha fet una reserva. Places disponibles: 0
```

**30 % reserva:** dura molt més i surten molts "no ha pogut cancel·lar", però al final també es bloqueja (a mi, unes 124 línies).

```
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-8 ha fet una reserva. Places disponibles: 4
Assistent-5 ha cancel·lat una reserva. Places disponibles: 1
...
Assistent-3 ha fet una reserva. Places disponibles: 0
Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
```

Com més es reserva, abans s'atura. Com més es cancel·la, més triga, però al final s'acaba aturant igualment.

### 3. Per què la llista i no un enter?

Amb un enter no sabríem qui té reserva, i qualsevol assistent podria cancel·lar-ne una sense tenir-ne cap, sumant places de més. Amb la llista, `remove` només funciona si l'assistent hi és:

```java
if (assistents.remove(assistent)) {
    placesDisponibles++;
    notifyAll();
} else {
    System.out.println(... "no ha pogut cancel·lar una reserva inexistent" ...);
}
```