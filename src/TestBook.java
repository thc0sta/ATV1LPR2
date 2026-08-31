public class TestBook {
    public static void main(String[] args) {
        Author[] authors = new Author[2];

        authors[0] = new Author(
                "Théo Vera Aguiar da Costa",
                "theodacosta@gmail.com",
                'm'
        );

        authors[1] = new Author(
                "Guilherme Torres Postigo",
                "guilhermepostigo@gmail",
                'm'
        );

        Book testeBook = new Book(
                "Java for Dummy",
                authors,
                19.99,
                99
        );

        // Teste dos getters
        System.out.println("Nome: " + testeBook.getName());
        System.out.println("Preço: " + testeBook.getPrice());
        System.out.println("Quantidade: " + testeBook.getQty());
        System.out.println("Autores: " + testeBook.getAuthorNames());

        // Teste do toString()
        System.out.println(testeBook);

        // Teste dos setters
        testeBook.setPrice(25.50);
        testeBook.setQty(120);

        System.out.println("Depois das alterações:");
        System.out.println("Preço: " + testeBook.getPrice());
        System.out.println("Quantidade: " + testeBook.getQty());
        System.out.println(testeBook);
    }
}

