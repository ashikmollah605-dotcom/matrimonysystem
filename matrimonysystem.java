import java.util.ArrayList;

abstract class Person {

    private String name;
    private int age;
    private String religion;
    private String address;
    private String picture;

    Person(String name, int age, String religion, String address, String picture) {
        this.name = name;
        this.age = age;
        this.religion = religion;
        this.address = address;
        this.picture = picture;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getReligion() { return religion; }
    public String getAddress() { return address; }
    public String getPicture() { return picture; }

    abstract void displayProfile();
}

class Bride extends Person {

    private String education;

    Bride(String name, int age, String religion, String address, String picture, String education) {
        super(name, age, religion, address, picture);
        this.education = education;
    }

    void displayProfile() {
        System.out.println("Bride Profile");
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Religion: " + getReligion());
        System.out.println("Address: " + getAddress());
        System.out.println("Education: " + education);
        System.out.println("Picture: " + getPicture());
    }
}

class Groom extends Person {

    private String profession;
    private int salary;

    Groom(String name, int age, String religion, String address, String picture, String profession, int salary) {
        super(name, age, religion, address, picture);
        this.profession = profession;
        this.salary = salary;
    }

    void displayProfile() {
        System.out.println("Groom Profile");
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Religion: " + getReligion());
        System.out.println("Address: " + getAddress());
        System.out.println("Profession: " + profession);
        System.out.println("Salary: " + salary);
        System.out.println("Picture: " + getPicture());
    }
}

public class MatrimonySystem {

    public static void main(String[] args) {

        ArrayList<Person> profiles = new ArrayList<>();

        Bride b1 = new Bride("Ayesha", 24, "Islam", "Dhaka", "ayesha.jpg", "BSc");
        Groom g1 = new Groom("Rahim", 28, "Islam", "Chittagong", "rahim.jpg", "Software Engineer", 60000);

        profiles.add(b1);
        profiles.add(g1);

        for (Person p : profiles) {
