public class Bicycle {
    // Attributes are private
    private String brand;
    private String type;
    private int gearCount;
    private String color;
    private double tireSize;

    // Constructor
    public Bicycle(String brand, String type, int gearCount, String color, double tireSize) {
        this.brand = brand;
        this.type = type;
        this.gearCount = gearCount;
        this.color = color;
        this.tireSize = tireSize;
    }

    // Getters & Setters
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public int getGearCount() {
        return gearCount;
    }
    public void setGearCount(int gearCount) {
        this.gearCount = gearCount;
    }

    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }

    public double getTireSize() {
        return tireSize;
    }
    public void setTireSize(double tireSize) {
        this.tireSize = tireSize;
    }

    // Methods (public)
    public void pedal() {
        System.out.println("Bicycle is pedaling...");
    }
    public void brake() {
        System.out.println("Bicycle is braking...");
    }
    public void changeGear(int gear) {
        System.out.println("Changing gear to " + gear);
    }
    public void turn(String direction) {
        System.out.println("Turning " + direction);
    }
    public void park() {
        System.out.println("Bicycle parked.");
    }
}
