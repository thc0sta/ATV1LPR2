public class TestPerson {
    public static void main(String[] args) {
        Person person = new Person(
                "Carlos",
                "Rua A, 100"
        );

        System.out.println("Nome: " + person.getName());
        System.out.println("Endereço: " + person.getAddress());

        person.setAddress("Rua B, 200");

        System.out.println("Novo endereço: " + person.getAddress());
        System.out.println(person);
    }
}
