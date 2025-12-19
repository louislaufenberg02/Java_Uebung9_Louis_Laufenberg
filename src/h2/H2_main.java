package h2;

import java.util.ArrayList;

public class H2_main {
	public static void main(String[] args) {
		// ===== Passagiere erstellen =====
        Passenger anna  = new Passenger("Anna", 2, true);
        Passenger ben   = new Passenger("Ben", 3, false);
        Passenger clara = new Passenger("Clara", 1, true);
        Passenger david = new Passenger("David", 2, false);
        Passenger louis = new Passenger("Louis", 8, true);

        // ===== Busse erstellen =====
        Bus busA = new Bus();
        Bus busB = new Bus();

        // ===== enterBus testen =====
        busA.enterBus(anna);
        busA.enterBus(ben);
        busA.enterBus(clara);
        busA.enterBus(louis);

        System.out.println("Bus A nach enterBus:");
        System.out.println(busA);
        System.out.println();

        // ===== nextStop() ohne Zusteiger =====
        busA.nextStop(); // visited +1, evtl. Aussteiger

        System.out.println("Bus A nach 1. Haltestelle (ohne Boarding):");
        System.out.println(busA);
        System.out.println();

        // ===== nextStop() mit Zusteigern =====
        Passenger[] boarding = { david };
        busA.nextStop(boarding);

        System.out.println("Bus A nach 2. Haltestelle (David steigt ein):");
        System.out.println(busA);
        System.out.println();

        // ===== findPassengersWithoutTickets testen =====
        ArrayList<Passenger> removed = busA.findPassengersWithoutTickets();

        System.out.println("Entfernte Passagiere ohne Ticket:");
        System.out.println(removed);
        System.out.println();

        System.out.println("Bus A nach Ticketkontrolle:");
        System.out.println(busA);
        System.out.println();

        // ===== transferPassengers testen =====
        String[] transferNames = { "Louis" };
        busA.transferPassengers(busB, transferNames);

        System.out.println("Bus A nach Umsteigen:");
        System.out.println(busA);

        System.out.println("Bus B nach Umsteigen:");
        System.out.println(busB);
	}
}
