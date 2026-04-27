public class LETTER {
    String name;
    String birthDate;
    String phoneNumber;
    LETTER next;

    LETTER(String name, String birthDate, String phoneNumber) {
        this.name = name;
        this.birthDate = birthDate;
        this.phoneNumber = phoneNumber;
        this.next = null;
    }
}
