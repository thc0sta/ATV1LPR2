
public class TestAuthor {
    public static void main(String[] args) {
        // Teste do construtor
        Author author = new Author(
                "Wellington Tuler",
                "tulermoraes@yahoo.com",
                'm'
        );

        // Teste dos getters
        System.out.println("Nome: " + author.getName());
        System.out.println("E-mail: " + author.getEmail());
        System.out.println("Gênero: " + author.getGender());

        // Teste do toString()
        System.out.println(author);

        // Teste do setter
        author.setEmail("novoemail@email.com");

        System.out.println("E-mail alterado: " + author.getEmail());
        System.out.println(author);
    }
}

