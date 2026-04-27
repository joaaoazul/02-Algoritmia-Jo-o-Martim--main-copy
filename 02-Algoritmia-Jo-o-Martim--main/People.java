import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class People {

    Person listHead;

    People(String dataFilePath) {
        listHead = null;
        loadFromFileInternal(dataFilePath);
    }

    boolean addPerson(String name, String birthDate, String phoneNumber) {
        String safeName = normalize(name);
        String safeBirthDate = normalize(birthDate);
        String safePhoneNumber = normalize(phoneNumber);

        if (!isValidPersonData(safeName, safeBirthDate, safePhoneNumber)) {
            return false;
        }

        Person newPerson = new Person(safeName, safeBirthDate, safePhoneNumber);

        if (listHead == null) {
            listHead = newPerson;
            return true;
        }

        Person current = listHead;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newPerson;
        return true;
    }

    void showPeople() {
        Person current = listHead;

        if (current == null) {
            System.out.println("list is empty");
            return;
        }

        while (current != null) {
            System.out.println("Name: " + current.name);
            System.out.println("Birth date: " + current.birthDate);
            System.out.println("Phone number: " + current.phoneNumber);
            System.out.println();
            current = current.next;
        }
    }

    void loadFromFile(String dataFilePath) {
        loadFromFileInternal(dataFilePath);
    }

    private void loadFromFileInternal(String dataFilePath) {
        if (!isValidFilePath(dataFilePath)) {
            System.out.println("Invalid input file path");
            return;
        }

        listHead = null;
        try (BufferedReader in = new BufferedReader(new FileReader(dataFilePath))) {
            String name;
            while ((name = in.readLine()) != null) {
                String birthDate = in.readLine();
                String phoneNumber = in.readLine();

                if (birthDate == null || phoneNumber == null) {
                    System.out.println("Incomplete record found and ignored.");
                    break;
                }

                if (!addPerson(name, birthDate, phoneNumber)) {
                    System.out.println("Invalid record ignored: " + name);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + dataFilePath);
        }
    }

    void saveToFile(String outputFilePath) {
        if (!isValidFilePath(outputFilePath)) {
            System.out.println("Invalid output file path.");
            return;
        }

        try (BufferedWriter out = new BufferedWriter(new FileWriter(outputFilePath))) {
            Person current = listHead;
            while (current != null) {
                out.write(current.name);
                out.newLine();
                out.write(current.birthDate);
                out.newLine();
                out.write(current.phoneNumber);
                out.newLine();
                current = current.next;
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + outputFilePath);
        }
    }

    void splitByGender(String femaleFilePath, String maleFilePath) {
        if (!isValidFilePath(femaleFilePath) || !isValidFilePath(maleFilePath)) {
            System.out.println("Invalid split file path.");
            return;
        }

        if (listHead == null) {
            System.out.println("List is empty. Nothing to split.");
            return;
        }

        try (
            BufferedWriter outFemale = new BufferedWriter(new FileWriter(femaleFilePath));
            BufferedWriter outMale = new BufferedWriter(new FileWriter(maleFilePath))
        ) {
            Person current = listHead;
            while (current != null) {
                String firstName = getFirstName(current.name);
                char lastChar = Character.toLowerCase(firstName.charAt(firstName.length() - 1));

                if (lastChar == 'a') {
                    outFemale.write(current.name);
                    outFemale.newLine();
                    outFemale.write(current.birthDate);
                    outFemale.newLine();
                    outFemale.write(current.phoneNumber);
                    outFemale.newLine();
                } else {
                    outMale.write(current.name);
                    outMale.newLine();
                    outMale.write(current.birthDate);
                    outMale.newLine();
                    outMale.write(current.phoneNumber);
                    outMale.newLine();
                }

                current = current.next;
            }
        } catch (IOException e) {
            System.out.println("Error splitting by gender");
        }
    }

    private String getFirstName(String fullName) {
        String cleanName = fullName == null ? "" : fullName.trim();
        if (cleanName.isEmpty()) {
            return "x";
        }

        int spacePosition = cleanName.indexOf(' ');
        if (spacePosition == -1) {
            return cleanName;
        }

        return cleanName.substring(0, spacePosition);
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim();
    }

    private boolean isValidFilePath(String filePath) {
        return filePath != null && !filePath.trim().isEmpty();
    }

    private boolean isValidPersonData(String name, String birthDate, String phoneNumber) {
        return isValidName(name) && isValidBirthDate(birthDate) && isValidPhoneNumber(phoneNumber);
    }

    private boolean isValidName(String name) {
        return name != null && !name.isBlank();
    }

    private boolean isValidBirthDate(String birthDate) {
        if (birthDate == null || !birthDate.matches("\\d{2}/\\d{2}/\\d{4}")) {
            return false;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

        try {
            LocalDate.parse(birthDate, formatter);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    private boolean isValidPhoneNumber(String phoneNumber) {
        return phoneNumber != null && phoneNumber.matches("\\d{9}");
    }
}
