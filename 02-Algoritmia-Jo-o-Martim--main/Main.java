import java.util.Scanner;

public class Main {
    // Menu simples para o utilizador executar as operações pedidas no trabalho.
    public static void main(String[] args) {

        String baseFile = "data.bin";
        String femaleFile = "Female.bin";
        String maleFile = "Male.bin";

	    People people = new People(baseFile);
	    boolean running = true;

	    try (Scanner scanner = new Scanner(System.in)) {

		    while (running) {

			    printMenu();
			    System.out.print("Choose an option: ");
			    String option = scanner.nextLine().trim();

			    switch (option) {
                    case "1" -> {
                        System.out.println("\n--- Current people list ---");
                        people.showPeople();
                    }
                    case "2" -> {
                        System.out.print("Name: ");
                        String name = scanner.nextLine().trim();

                        System.out.print("Birth date (dd/mm/yyyy): ");
                        String birthDate = scanner.nextLine().trim();

                        System.out.print("Phone number: ");
                        String phoneNumber = scanner.nextLine().trim();

                        if (people.addPerson(name, birthDate, phoneNumber)) {
                            System.out.println("Person added successfully.");
                        } else {
                            System.out.println("Invalid person data. Check name, date and phone number.");
                        }
                    }
                    case "3" -> {
                        people.saveToFile(baseFile);
                        System.out.println("List saved to " + baseFile + ".");
                    }
                    case "4" -> {
                        people.splitByGender(femaleFile, maleFile);
                        System.out.println("Files generated: " + femaleFile + " and " + maleFile + ".");
                    }
                    case "5" -> {
                        people.loadFromFile(baseFile);
                        System.out.println("List reloaded from " + baseFile + ".");
                    }
                    case "0" -> {
                        people.saveToFile(baseFile);
                        System.out.println("List saved. Exiting program.");
                        running = false;
                    }
                    default -> System.out.println("Invalid option. Please try again.");
                }

			    System.out.println();
		    }
	    }
    }

    private static void printMenu() {
        System.out.println("=== People Manager ===");
        System.out.println("1 - Show people");
        System.out.println("2 - Add person");
        System.out.println("3 - Save list to data.bin");
        System.out.println("4 - Split list into Female.bin and Male.bin");
        System.out.println("5 - Reload list from data.bin");
        System.out.println("0 - Exit");
    }
}
