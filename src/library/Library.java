package library;

public class Library {
    private String name;
    private int year;
    private boolean open;

    public Library() {
        this.name = "No name";
        this.year = 2000;
        this.open = false;
    }

    public Library(String name, int year, boolean open) {
        this.name = name;
        this.year = year;
        this.open = open;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public int getAge() {
        return 2026 - year;
    }

    public void changeStatus() {
        open = !open;
    }

    public void printInfo() {
        System.out.println("Library: " + name + ", founded: " + year + ", open: " + open);
    }
}
