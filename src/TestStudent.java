public class TestStudent {
    public static void main(String[] args) {
        Student student = new Student(
                "Ana",
                "Rua das Flores, 10",
                "Análise e Desenvolvimento de Sistemas",
                2,
                850.50
        );

        // Métodos herdados de Person
        System.out.println("Nome: " + student.getName());
        System.out.println("Endereço: " + student.getAddress());

        student.setAddress("Avenida Brasil, 500");

        System.out.println("Novo endereço: " + student.getAddress());

        // Getters próprios de Student
        System.out.println("Programa: " + student.getProgram());
        System.out.println("Ano: " + student.getYear());
        System.out.println("Mensalidade: " + student.getFee());

        // Setters próprios de Student
        student.setProgram("Sistemas de Informação");
        student.setYear(3);
        student.setFee(950.75);

        System.out.println("Programa alterado: " + student.getProgram());
        System.out.println("Ano alterado: " + student.getYear());
        System.out.println("Mensalidade alterada: " + student.getFee());

        // Teste do toString()
        System.out.println(student);
    }
}

