public class Customer {
    private String id;
    private String name;
    private String gender;
    private String phone;
    private String password;
    private String address;
    private String birthdate;
    private int age;

    public Customer(String id, String name, String gender, String phone, String password, String address,
            String birthdate) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.phone = phone;
        this.password = password;
        this.address = address;
        this.birthdate = birthdate;
    }

    public Customer(){
        
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String getPhone() {
        return phone;
    }

    public String getPassword() {
        return password;
    }

    public String getAddress() {
        return address;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public int getAge(){
        return age;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public void setAge(int age){
        this.age = age;
    }

    // Format birthdate from "yyMMdd" to "dd-MM-yyyy"
    public String getBirthdateFormatted() {
        if (birthdate.length() != 6)
            return birthdate;

        char[] src = birthdate.toCharArray();
        char[] dd = new char[2], mm = new char[2], yy = new char[2];

        System.arraycopy(src, 4, dd, 0, 2); // day
        System.arraycopy(src, 2, mm, 0, 2); // month
        System.arraycopy(src, 0, yy, 0, 2); // year

        int year = Integer.parseInt(new String(yy));
        if(year >= 50){
            year += 1900;
        }else{
            year += 2000;
        }
        
        this.age = 2025-year;

        return new String(dd) + "-" + new String(mm) + "-" + year;
        
    }

    @Override
    public String toString() {
        return id + "|" + name + "|" + gender + "|" + phone + "|" + password + "|" + address + "|" + birthdate + "|" + age;
    }
}
