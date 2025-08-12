
public class Employee extends Customer {
    private double salary;
    private String position; // e.g. Admin, FullTime, PartTime


    public Employee(String id, String name, String gender, String phone, String password, String address,
                    String birthdate, String position, double salary) {
        super(id, name, gender, phone, password, address, birthdate);
        this.salary = salary;
        this.position = position;
    }

    public Employee(String id, String name, String gender, String phone, String password, String address,
                    String birthdate, String position, String salary) {
        super(id, name, gender, phone, password, address, birthdate);
        this.salary =  Double.parseDouble(salary);
        this.position = position;
    }

    public Employee() {
        super();
    }

    // Getters
    public double getSalary() {
        return salary;
    }

    public String getPosition() {
        return position;
    }

    // Setters
    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return super.toString() + "|" + position + "|" + salary;
    }
}
