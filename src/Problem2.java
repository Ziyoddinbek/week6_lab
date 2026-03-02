public class Problem1 {
    public static void main(String[] args) {

        // Create Person
        Person owner1 = new Person("John Doe", "123 Main St",
                "555-1234", "john@email.com");

        Person owner2 = new Person(owner1);

        // Test Vehicle
        Vehicle v1 = new Vehicle("Toyota", 4, owner1);
        Vehicle v2 = new Vehicle(v1);

        System.out.println("Vehicle 1:");
        System.out.println(v1);
        System.out.println("Vehicle 2:");
        System.out.println(v2);

        System.out.println("Vehicles equal? " + v1.equals(v2));

        // Test Truck
        Truck t1 = new Truck("Ford", 8, owner1, 2.5, 5.0);
        Truck t2 = new Truck(t1);

        System.out.println("\nTruck 1:");
        System.out.println(t1);
        System.out.println("Truck 2:");
        System.out.println(t2);

        System.out.println("Trucks equal? " + t1.equals(t2));

        // Modify and test setter
        t2.setLoadCapacity(3.0);
        System.out.println("\nAfter modifying Truck 2 load capacity:");
        System.out.println("Trucks equal? " + t1.equals(t2));
    }
}