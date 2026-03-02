public class Vehicle {
    private String manufacturer;
    private int cylinders;
    private Person owner;

    public Vehicle() {
        manufacturer = "";
        cylinders = 0;
        owner = new Person();
    }

    public Vehicle(String manufacturer, int cylinders, Person owner) {
        this.manufacturer = manufacturer;
        this.cylinders = cylinders;
        this.owner = new Person(owner); // deep copy
    }

    // Copy constructor
    public Vehicle(Vehicle other) {
        this.manufacturer = other.manufacturer;
        this.cylinders = other.cylinders;
        this.owner = new Person(other.owner);
    }

    // Getters and Setters
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public int getCylinders() { return cylinders; }
    public void setCylinders(int cylinders) { this.cylinders = cylinders; }

    public Person getOwner() { return new Person(owner); }
    public void setOwner(Person owner) { this.owner = new Person(owner); }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass())
            return false;

        Vehicle other = (Vehicle) obj;
        return manufacturer.equals(other.manufacturer) &&
                cylinders == other.cylinders &&
                owner.equals(other.owner);
    }

    @Override
    public String toString() {
        return "Manufacturer: " + manufacturer +
                ", Cylinders: " + cylinders +
                ", " + owner;
    }
}