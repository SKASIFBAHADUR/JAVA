package oops.inheritance;

class Parent {

    int parentAge = initializeParent();

    int initializeParent() {
        System.out.println("Parent field initialization");
        return 40;
    }

    Parent() {
        System.out.println(parentAge);
        System.out.println("Parent constructor");

    }
}

class Child extends Parent {

    int childAge = initializeChild();

    int initializeChild() {
        System.out.println("Child field initialization");
        return 22;
    }

    Child() {
        System.out.println(childAge);
        System.out.println("Child constructor");
    }
}

public class ConstructorInheritance {

    public static void main(String[] args) {

        Child child = new Child();

    }
}