package addressbook;

public class Contact {

    private String firstName;
    private String lastName;
    private String address;
    private String city;
    private String state;
    private int zip;
    private int phoneNumber;
    private String email;

    public Contact() {
    }

    public Contact(String firstName, String lastName, String address, String city, String state, int zip, int phoneNumber, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }



    public String getLastName() {
        return lastName;
    }



    public String getAddress() {
        return address;
    }



    public String getCity() {
        return city;
    }



    public String getState() {
        return state;
    }


    public int getZip() {
        return zip;
    }



    public int getPhoneNumber() {
        return phoneNumber;
    }


    public String getEmail() {
        return email;
    }



    @Override
    public String toString() {
        return "contact{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", zip=" + zip +
                ", phoneNumber=" + phoneNumber +
                ", email='" + email + '\'' +
                '}';
    }
}

