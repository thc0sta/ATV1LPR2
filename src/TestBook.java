public class TestBook {

    public static void main(String[] args) {

        // CRIAÇÃO DOS AUTORES
        Author[] authors = new Author[2];

        authors[0] = new Author(
                "Autor 01",
                "autor01@somewhere.com.br",
                'm'
        );

        authors[1] = new Author(
                "Autor 02",
                "autor02@nowhere.com.br",
                'm'
        );


        // CRIAÇÃO DO LIVRO
        Book testeBook = new Book(
                "Java for Dummy",
                authors,
                20.00,
                100
        );

        // TESTE
        System.out.println("TESTE DO BOOK");
        System.out.println(testeBook);
    }
}