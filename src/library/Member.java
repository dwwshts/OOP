package library;

public class Member {
    private String name;
    private int age;
    private boolean active;

    public Member() {
        this.name = "No name";
        this.age = 18;
        this.active = true;
    }

    public Member(String name, int age, boolean active) {
        this.name = name;
        this.age = age;
        this.active = active;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Wrong age!");
        }
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isAdult() {
        return age >= 18;
    }

    public void borrowBook(Book book) {
        if (active && book.isAvailable()) {
            book.takeCopy();
            System.out.println(name + " took " + book.getTitle());
        } else {
            System.out.println(name + " can not take " + book.getTitle());
        }
    }

    public void printInfo() {
        System.out.println("Member: " + name + ", age: " + age + ", active: " + active);
    }
}
