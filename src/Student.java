public class Student extends Person {

    private String program;
    private int year;
    private double fee;

    // construtor
    public Student(
            String name,
            String address,
            String program,
            int year,
            double fee) {

        super(name, address);

        this.program = program;
        this.year = year;
        this.fee = fee;
    }

    // getter do pograma
    public String getProgram() {
        return program;
    }

    // setter do pograma
    public void setProgram(String program) {
        this.program = program;
    }

    // getter do ano
    public int getYear() {
        return year;
    }

    // setter do ano
    public void setYear(int year) {
        this.year = year;
    }

    // getter da mensalidade
    public double getFee() {
        return fee;
    }

    // setter da mensalidade
    public void setFee(double fee) {
        this.fee = fee;
    }

    // toString
    @Override
    public String toString() {
        return "Student[" + super.toString()
                + ", program=" + program
                + ",year=" + year
                + ", fee=" + fee + "]";
    }
}