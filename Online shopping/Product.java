public class Product {
    private String id;
    private String name;
    private double price;
    private int unit;
    private String os;
    private String storage;
    private int ram;
    private int battery;
    private String colour;

    // Constructor
    public Product(String id, String name, String price, String unit, String os, String storage, String ram,
            String battery, String colour) {
        this.id = id;
        this.name = name;
        this.price = Double.parseDouble(price); // Change the string to double format
        this.unit = Integer.parseInt(unit); // Change the string to int format
        this.os = os;
        this.storage = storage;
        this.ram = Integer.parseInt(ram);
        this.battery = Integer.parseInt(battery);
        this.colour = colour;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getUnit() {
        return unit;
    }

    public void setUnit(int unit) {
        this.unit = unit;
    }

    public String getOs() {
        return os;
    }

    public void setOs(String os) {
        this.os = os;
    }

    public String getStorage() {
        return storage;
    }

    public void setStorage(String storage) {
        this.storage = storage;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getBattery() {
        return battery;
    }

    public void setBattery(int battery) {
        this.battery = battery;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    // Override toString for formatted output
    @Override
    public String toString() {
        return String.format("%-8s %-8d %-10.2f %-26s %-10s %-10s %-8s %-10s %s",
                id, unit, price, name, os, storage, ram, battery, colour);
    }
}
