public class TestPerson {

    public static void main(String[] args) {


        // teste da classe perosn
        System.out.println("TESTE DA CLASSE PERSON");
        Person person = new Person(
                "Théo da Costa",
                "Rua A, 100"
        );
        System.out.println("Nome: " + person.getName());
        System.out.println("Endereço: " + person.getAddress());
        person.setAddress("Rua B, 200");
        System.out.println("Novo endereço: " + person.getAddress());
        System.out.println("ToString:");
        System.out.println(person);
        System.out.println();



        // teste da classe estudante
        System.out.println("TESTE DA CLASSE STUDENT");
        Student student = new Student(
                "Théo da Costa",
                "Rua A, 100",
                "ADS",
                2026,
                850.00
        );

        // getters
        System.out.println("Nome: " + student.getName());
        System.out.println("Endereço: " + student.getAddress());
        System.out.println("Programa: " + student.getProgram());
        System.out.println("Ano: " + student.getYear());
        System.out.println("Mensalidade: " + student.getFee());

        System.out.println();

        // setter de endereço herdado
        student.setAddress("Rua C, 300");

        // setter de pograma
        student.setProgram("Análise e Desenvolvimento de Sistemas");

        // setter de ano
        student.setYear(2027);

        // setter de mensalidade
        student.setFee(950.00);

        // verificação dos setters
        System.out.println("Depois dos setters:");
        System.out.println("Endereço: " + student.getAddress());
        System.out.println("Programa: " + student.getProgram());
        System.out.println("Ano: " + student.getYear());
        System.out.println("Mensalidade: " + student.getFee());
        System.out.println();

        // toString
        System.out.println("ToString:");
        System.out.println(student);
        System.out.println();



        // teste da classe staff
        System.out.println("TESTE DA CLASSE STAFF");
        Staff staff = new Staff(
                "Professor Java",
                "Rua D, 400",
                "IFSP",
                5000.00
        );
        // getters
        System.out.println("Nome: " + staff.getName());
        System.out.println("Endereço: " + staff.getAddress());
        System.out.println("Escola: " + staff.getSchool());
        System.out.println("Salário: " + staff.getPay());
        System.out.println();

        // setter herdado
        staff.setAddress("Rua E, 500");

        // setter da escola
        staff.setSchool("IFSP - Campus Cubatão");

        // setter do salário
        staff.setPay(5500.00);

        // verificação dos setters
        System.out.println("Depois dos setters:");
        System.out.println("Endereço: " + staff.getAddress());
        System.out.println("Escola: " + staff.getSchool());
        System.out.println("Salário: " + staff.getPay());
        System.out.println();

        // toString
        System.out.println("ToString:");
        System.out.println(staff);
    }
}