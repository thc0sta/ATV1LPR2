public class Staff extends Person {

    private String school;
    private double pay;

    // construtor
    public Staff(
            String name,
            String address,
            String school,
            double pay) {

        super(name, address);

        this.school = school;
        this.pay = pay;
    }

    // getter da escola
    public String getSchool() {
        return school;
    }

    // setter da escola
    public void setSchool(String school) {
        this.school = school;
    }

    // getter do salário
    public double getPay() {
        return pay;
    }

    // setter do salário
    public void setPay(double pay) {
        this.pay = pay;
    }

    @Override
    public String toString() {
        return "Staff[" + super.toString()
                + ", school=" + school
                + ",pay=" + pay + "]";
    }
}