package oops.inheritance;

class parent1 {

    void display() {
        System.out.println("Parent display");
    }
}

class child1 extends parent1 {

    @Override
    void display() {
        System.out.println("Child display");
    }
}

public class master {

    public static void main(String[] args) {
     parent1 obj = new child1();

     obj.display();
    }
}
