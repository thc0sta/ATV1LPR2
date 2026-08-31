public class TestStaff {
    public static void main(String[] args) {
        Staff staff = new Staff(
                "João",
                "Rua Central, 20",
                "Instituto Federal",
                3500.00
        );

        // Métodos herdados de Person
        System.out.println("Nome: " + staff.getName());
        System.out.println("Endereço: " + staff.getAddress());

        staff.setAddress("Rua Nova, 300");

        System.out.println("Novo endereço: " + staff.getAddress());

        // Getters próprios de Staff
        System.out.println("Escola: " + staff.getSchool());
        System.out.println("Pagamento: " + staff.getPay());

        // Setters próprios de Staff
        staff.setSchool("Escola Técnica Estadual");
        staff.setPay(4200.00);

        System.out.println("Escola alterada: " + staff.getSchool());
        System.out.println("Pagamento alterado: " + staff.getPay());

        // Teste do toString()
        System.out.println(staff);
    }
}

