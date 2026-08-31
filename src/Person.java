public class Person {

    private String name;
    private String address;

    // Construtor
    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // getter do nome
    public String getName() {
        return name;
    }

    // getter do endereço
    public String getAddress() {
        return address;
    }

    // setter do endereço
    public void setAddress(String address) {
        this.address = address;
    }

    // toString
    @Override
    public String toString() {
        return "Person[name=" + name
                + ", address=" + address + "]";
    }
}