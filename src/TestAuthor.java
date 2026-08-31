
public class TestAuthor {

    public static void main(String[] args) {

        // teste construtor

        Author author = new Author(
                "Théo da Costa",
                "theodacosta1307@gmail.com",
                'm'
        );
        System.out.println("TESTE CONSTRUTOR");
        System.out.println("Autor criado com sucesso!");
        System.out.println();

        // teste do getter
        System.out.println("TESTE DOS GETTERS");
        System.out.println("Nome: " + author.getName());
        System.out.println("E-mail: " + author.getEmail());
        System.out.println("Gênero: " + author.getGender());
        System.out.println();


        // teste do setter
        System.out.println("TESTE DO SETTER");
        System.out.println("E-mail antes: " + author.getEmail());
        author.setEmail("novoemail@gmail.com");
        System.out.println("E-mail depois: " + author.getEmail());
        System.out.println();


        // teste do tostring
        System.out.println("TESTE DO TOSTRING");
        System.out.println(author);
    }
}