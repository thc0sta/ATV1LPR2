public class TesteAuthor {

    public static void main(String[] args) {
        // Testar construtor com os dados
        Author author = new Author("Théo da Costa", "theo.costa@aluno.ifsp.edu.br", 'm');

        // Verificar o método toString
        System.out.println("Saída do toString():");
        System.out.println(author.toString());
        System.out.println();

        // Testar o Setter
        author.setEmail("theo.costa@gmail.com");
        System.out.println("Email após o uso do Setter: " + author.getEmail());
        System.out.println();

        // Testar os Getters
        System.out.println("Retorno dos Getters individuais:");
        System.out.println("Nome: " + author.getName());
        System.out.println("Email: " + author.getEmail());
        System.out.println("Gênero: " + author.getGender());
    }
}
