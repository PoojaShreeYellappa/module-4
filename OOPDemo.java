// Book class with toString()
class Book {
    private String title;
    private double price;

    Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Book[title=" + title + ", price=" + price + "]";
    }
}

// Car class
class Car {
    private String model;

    Car(String model) {
        this.model = model;
    }
}

// Student class with equals() and hashCode()
class Student {
    private int rollNumber;
    private String name;

    Student(int rollNumber, String name) {
        this.rollNumber = rollNumber;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;
        Student other = (Student) obj;
        return this.rollNumber == other.rollNumber;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(rollNumber);
    }
}

// Movie class with toString()
class Movie {
    private String name;
    private String director;
    private double rating;

    Movie(String name, String director, double rating) {
        this.name = name;
        this.director = director;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Movie[name=" + name + ", director=" + director + ", rating=" + rating + "]";
    }
}

// Player class with hashCode based on age
class Player {
    private String name;
    private int age;

    Player(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(age); // Same hash for players with same age
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof Player)) return false;
        Player other = (Player) obj;
        return this.age == other.age;
    }
}

// Main class
public class OOPDemo {
    public static void main(String[] args) {
        // 1. Book example
        Book b = new Book("Java", 500);
        System.out.println(b); // Uses overridden toString()
        System.out.println();

        // 2. Car example
        Car car = new Car("Tesla Model 3");
        System.out.println("Car runtime class: " + car.getClass().getName());
        System.out.println();

        // 3. Student example
        Student s1 = new Student(101, "Alice");
        Student s2 = new Student(101, "Bob");
        System.out.println("s1 equals s2? " + s1.equals(s2));
        System.out.println("s1 hashCode: " + s1.hashCode());
        System.out.println("s2 hashCode: " + s2.hashCode());
        System.out.println();

        // 4. Movie example
        Movie m = new Movie("Inception", "Christopher Nolan", 9.0);
        System.out.println(m);
        System.out.println();

        // 5. Player example
        Player p1 = new Player("John", 25);
        Player p2 = new Player("Mike", 25);
        System.out.println("p1 hashCode: " + p1.hashCode());
        System.out.println("p2 hashCode: " + p2.hashCode());
        System.out.println("p1 equals p2? " + p1.equals(p2));
    }
}
