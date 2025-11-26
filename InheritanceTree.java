import java.util.*;
class WrongAge extends Exception {
    public WrongAge() {
        super("Father's age cannot be less than zero");
    }
}
class InvalidAge extends Exception {
    public InvalidAge() {
        super("Father's age cannot be less than son's age");
    }
}
class Father {
    int f;

    Father(int f) throws WrongAge {
        if (f < 0) {


             
            throw new WrongAge();
        }
        this.f = f;
    }
}
class Son extends Father {
    int s;

    Son(int f, int s) throws WrongAge, InvalidAge {
        super(f);
        if (f < s) {
            throw new InvalidAge();
        }
        this.s = s;
    }

    void display() {
        System.out.println("Father's age = " + f);
        System.out.println("Son's age = " + s);
    }
}
public class InheritanceTree {
    public static void main(String[] args) {
        try {
            Father father = new Father(30);
            Son son = new Son(30, 10);
            son.display();
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }
}
