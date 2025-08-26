class Person {
    protected String name;
    protected int id;

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public void displayPersonDetails() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }
}

interface Worker {
    void performDuties();
}

class Chef extends Person implements Worker {
    private String specialty;

    public Chef(String name, int id, String specialty) {
        super(name, id);
        this.specialty = specialty;
    }

    public void performDuties() {
        System.out.println("Chef Duties: Cooking delicious " + specialty + " dishes.");
    }
}

class Waiter extends Person implements Worker {
    private String section;

    public Waiter(String name, int id, String section) {
        super(name, id);
        this.section = section;
    }

    public void performDuties() {
        System.out.println("Waiter Duties: Serving customers in section " + section + ".");
    }
}

public class RestaurantManagement {
    public static void main(String[] args) {
        Chef chef = new Chef("Arjun", 101, "Italian");
        Waiter waiter = new Waiter("Ravi", 202, "Outdoor");

        chef.displayPersonDetails();
        chef.performDuties();

        System.out.println();

        waiter.displayPersonDetails();
        waiter.performDuties();
    }
}
