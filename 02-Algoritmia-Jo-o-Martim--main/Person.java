public class Person {
    String name;
    String birthDate;
    String phoneNumber;
    Person next;

    Person(String name, String birthDate, String phoneNumber) {
        this.name = name;
        this.birthDate = birthDate;
        this.phoneNumber = phoneNumber;
        this.next = null;
    }
}
