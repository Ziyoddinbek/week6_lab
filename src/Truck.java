public class Truck extends Vehicle {
    private double loadCapacity;    // in tons
    private double towingCapacity;  // in tons

    public Truck() {
        super();
        loadCapacity = 0.0;
        towingCapacity = 0.0;
    }

    public Truck(String manufacturer, int cylinders, Person owner,
                 double loadCapacity, double towingCapacity) {
        super(manufacturer, cylinders, owner);
        this.loadCapacity = loadCapacity;
        this.towingCapacity = towingCapacity;
    }

    // Copy constructor
    public Truck(Truck other) {
        super(other);
        this.loadCapacity = other.loadCapacity;
        this.towingCapacity = other.towingCapacity;
    }

    // Getters and Setters
    public double getLoadCapacity() { return loadCapacity; }
    public void setLoadCapacity(double loadCapacity) { this.loadCapacity = loadCapacity; }

    public double getTowingCapacity() { return towingCapacity; }
    public void setTowingCapacity(double towingCapacity) { this.towingCapacity = towingCapacity; }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj))
            return false;

        Truck other = (Truck) obj;
        return loadCapacity == other.loadCapacity &&
                towingCapacity == other.towingCapacity;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Load Capacity: " + loadCapacity + " tons" +
                ", Towing Capacity: " + towingCapacity + " tons";
    }
}