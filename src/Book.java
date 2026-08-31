public class Book {

    private String name;
    private Author[] authors;
    private double price;
    private int qty;

    // construtor
    public Book(String name, Author[] authors, double price, int qty) {
        this.name = name;

        // cópia do array para impedir alterações externas
        this.authors = authors.clone();

        this.price = price;
        this.qty = qty;
    }

    @Override
    public String toString() {

        StringBuilder result = new StringBuilder();

        result.append("Book[name=")
                .append(name)
                .append(",authors={");

        for (int i = 0; i < authors.length; i++) {

            result.append(authors[i]);

            if (i < authors.length - 1) {
                result.append(",");
            }
        }

        result.append("},price=")
                .append(price)
                .append(",qty=")
                .append(qty)
                .append("]");

        return result.toString();
    }
}