public class Address {
    private int houseNumber;
    private String street;
    private String city;
    private String country;

    public Address(int houseNumber, String street, String city, String country) {
        this.houseNumber = houseNumber;
        this.street = street;
        this.city = city;
        this.country = country;
    }

    public int getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(int houseNumber) {
        this.houseNumber = houseNumber;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        return "Address{" +
                "houseNumber :" + houseNumber +
                ", street :'" + street + '\'' +
                ", city :'" + city + '\'' +
                ", country :'" + country + '\'' +
                '}';
    }
}
