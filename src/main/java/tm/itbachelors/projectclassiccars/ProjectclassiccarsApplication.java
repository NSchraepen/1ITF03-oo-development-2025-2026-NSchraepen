package tm.itbachelors.projectclassiccars;

// Niels Schraepen - r0965634

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tm.itbachelors.projectclassiccars.model.*;

import java.time.LocalDate;
import java.util.ArrayList;

@SpringBootApplication
public class ProjectclassiccarsApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectclassiccarsApplication.class, args);

		System.out.println("\n-- PART 1 --");

		ArrayList<Owner> owners = new ArrayList<>();

		Owner niels = new Owner("Niels", "Schraepen");
		niels.setNationality("BE");
		niels.setYearOfBirth(2000);
		niels.addToWishList("Porsche 911");
		niels.addToWishList("Ferrari 250 GTO");
		owners.add(niels);

		Owner bart = new Owner("Bart", "Smeeder");
		owners.add(bart);

		Owner mario = new Owner("Mario", "Mario");
		mario.setNationality("IT");
		mario.addToWishList("Shelby Cobra");
		mario.addToWishList("Alfa Romeo Spider");
		mario.addToWishList("Fiat 500");
		owners.add(mario);

		// print each owner with their wishlist
		for (Owner o : owners) {
			System.out.println(o);
			System.out.println("Wish list of " + o.getFirstName() + ":");
			for (String wish : o.getWishList()) {
				System.out.println("-" + wish);
			}
			System.out.println();
		}

		System.out.println("\n-- PART 2 --");

		ArrayList<Staff> staffList = new ArrayList<>();

		Staff luigi = new Staff("Luigi", "Mario");
		luigi.setStartDate(LocalDate.of(2021, 2, 1));
		luigi.setSenior(true);
		staffList.add(luigi);

		Staff lisa = new Staff("Lisa", "Van den Brugge");
		lisa.setStartDate(LocalDate.of(2022, 5, 16));
		staffList.add(lisa);

		Staff annelies = new Staff("Annelies", "Leysen");
		annelies.setStartDate(LocalDate.of(2023, 3, 8));
		staffList.add(annelies);

		for (Staff s : staffList) {
			String line = s.isSenior() ? s.toString() + " *" : s.toString();
			System.out.println(line);
		}

		System.out.println("\n-- PART 3 --");

		ArrayList<Car> cars = new ArrayList<>();

		Car shelby = new Car("Shelby", "Cobra");
		shelby.setKilometers(45000);
		shelby.setPhoto("shelby_cobra.jpg");

		Maintenance m1 = new Maintenance("Oil Change", 60, 80.0);
		m1.setResponsible(luigi);
		shelby.addMaintenance(m1);

		Maintenance m2 = new Maintenance("Brake Inspection", 90, 75.0);
		m2.setResponsible(lisa);
		shelby.addMaintenance(m2);

		Maintenance m3 = new Maintenance("Spark Plug Replacement", 45, 70.0);
		m3.setResponsible(annelies);
		shelby.addMaintenance(m3);

		shelby.registerOwner(niels);
		cars.add(shelby);

		Car mazda = new Car("Mazda", "Miata MX-5 NA");
		mazda.setKilometers(32000);
		mazda.setPhoto("mazda_miata.jpg");

		Maintenance m4 = new Maintenance("Tire Rotation", 45, 60.0);
		m4.setResponsible(annelies);
		mazda.addMaintenance(m4);

		Maintenance m5 = new Maintenance("Engine Tune-Up", 120, 90.0);
		m5.setResponsible(luigi);
		mazda.addMaintenance(m5);

		mazda.registerOwner(mario);
		cars.add(mazda);

		// print each car with its maintenances and total cost
		for (Car c : cars) {
			System.out.println("\n** " + c.getName() + " **");
			System.out.println("This car has " + c.getNumberOfMaintenances() + " number of maintenances");
			double totalCost = 0;
			for (Maintenance m : c.getMaintenances()) {
				System.out.println("- " + m.getType() + ", duration: " + m.getDuration() + " minutes, rate: " + m.getHourlyRate() + ", price: " + m.getPrice() + " (Done by: " + m.getResponsible() + ")");
				totalCost += m.getPrice();
			}
			System.out.println("Total cost: " + totalCost);
		}

		System.out.println("\n-- PART 4 --");

		// loop through owners list and find myself
		for (Owner o : owners) {
			if (o.getSurname().equals("Schraepen")) {
				System.out.println(o);
			}
		}

		System.out.println("\nThe end ...");
		System.exit(0);

	}

}