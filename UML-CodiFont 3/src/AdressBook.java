import java.util.Arrays;

public class AdressBook {
    private int code;
    private Person[] people;
    private int nPeople;

    public AdressBook(int code, int nPeople) {
        this.people = new Person[nPeople];
        this.code = code;
    }

    public int getnPeople() {
        return nPeople;
    }

    public void setnPeople(int nPeople) {
        this.nPeople = nPeople;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public Person[] getPeople() {
        return people;
    }

    public void setPeople(Person[] people) {
        this.people = people;
    }

    @Override
    public String toString() {
        return "AdressBook{" +
                "code=" + code +
                ", people=" + Arrays.toString(people) +
                ", nPeople=" + nPeople +
                '}';
    }
}
