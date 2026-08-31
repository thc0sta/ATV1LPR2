// Aluno: Théo Vera Aguair da Costa CB3036944

public class Author {

    private String name;
    private String email;
    private char gender;

    // Construtor
    public Author(String name, String email, char gender) {
        this.name = name;
        this.email = email;
        this.gender = gender;
    }

    // Getter do nome
    public String getName() {
        return name;
    }

    // Getter do e-mail
    public String getEmail() {
        return email;
    }

    // Setter do e-mail
    public void setEmail(String email) {
        this.email = email;
    }

    // Getter do gênero
    public char getGender() {
        return gender;
    }

    // toString
    @Override
    public String toString() {
        return "Author[name=" + name
                + ",email=" + email
                + ",gender=" + gender + "]";
    }
}