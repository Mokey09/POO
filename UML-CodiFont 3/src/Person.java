public class Person {
    private String Name;
    private int PhoneNumber;
    private String EmailAddress;
    private AdressBook adressBook;
    private Adress adress;

    public Person(String name, int phoneNumber, String emailAddress) {
        Name = name;
        PhoneNumber = phoneNumber;
        EmailAddress = emailAddress;
    }

    public Adress getAdress() {
        return adress;
    }

    public void setAdress(Adress adress) {
        this.adress = adress;
    }



    public String getName() {
        return Name;
    }

    public void setName(String name) {
        if (name.isBlank()){
            System.out.println("el nombre no puede estar vacio!");
            Name = "";
        }
        Name = name;
    }

    public String getEmailAddress() {
        return EmailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        EmailAddress = emailAddress;
    }

    public int getPhoneNumber() {
        return PhoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        PhoneNumber = phoneNumber;
    }

    public AdressBook getAdressBook() {
        return adressBook;
    }

    public void setAdressBook(AdressBook adressBook) {
        this.adressBook = adressBook;
    }

    @Override
    public String toString() {
        return "Person{" +
                "Name='" + Name + '\'' +
                ", PhoneNumber=" + PhoneNumber +
                ", EmailAddress='" + EmailAddress + '\'' +
                ", adressBook=" + adressBook +
                ", adress=" + adress +
                '}';
    }
}
