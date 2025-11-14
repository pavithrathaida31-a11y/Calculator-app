package Assessment;

public class GrandFather {
    void displayGrandFather() {
        System.out.println("I am the Grandfather, Iam 70 years old");
    }
}

class Father extends GrandFather {

    void displayFather() {
        System.out.println("I am the Father, Iam 45 years old");
    }


class Son extends Father {

    void displaySon() {
        System.out.println("I am the Son, Iam 25 years old");
    }
}

class Main {

    public static void main(String[] args) {
        Son s = new Son();
        s.displayGrandFather();
        s.displayFather();
        s.displaySon();
    }
}


