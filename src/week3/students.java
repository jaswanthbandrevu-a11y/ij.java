package week3;

public class students {
    int id;
    String name;

    // 1. Added no-argument constructor
    public students() {
    }

    public students(int id) {
        this.id = id;
    }

    public students(String name) {
        this.name = name;
    }

    // 2. Added two-argument constructor
    public students(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // 3. Added display method
    public void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}

// 4. Removed 'public' keyword
class studentEX {
    // 5. Fixed main method signature
    public static void main(String[] args) {
        students obj = new students();
        students obj1 = new students(1, "jashuuu");

        obj.display();
        obj1.display();
    }
}