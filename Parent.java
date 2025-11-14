package Assessment;

public class Parent {
    void message() {
        System.out.println("Message from Parent");
    }
}

class Child extends Parent {
    @Override
    void message() {
        System.out.println("Message from Child");
    }

    public static void main(String[] args) {
        Child c = new Child();
        c.message();
    }

}
