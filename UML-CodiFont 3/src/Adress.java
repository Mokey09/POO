public class Adress {
    private String Street;
    private String City;
    private int PostalCode;
    private State state;

    public Adress(String street, String city, int postalCode) {
        Street = street;
        City = city;
        PostalCode = postalCode;
    }

    public String getStreet() {
        return Street;
    }

    public void setStreet(String street) {
        Street = street;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    public int getPostalCode() {
        return PostalCode;
    }

    public void setPostalCode(int postalCode) {
        PostalCode = postalCode;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }

    @Override
    public String toString() {
        return "Adress{" +
                "Street='" + Street + '\'' +
                ", City='" + City + '\'' +
                ", PostalCode=" + PostalCode +
                ", state=" + state +
                '}';
    }
}
