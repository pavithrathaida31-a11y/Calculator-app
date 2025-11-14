package Assessment;

public class ThisKeyword {
    int number;

    void sample(int number) {
        this.number = number;
    }

    void display() {
        System.out.println("Number is: " + number);
    }
}

class ThisMain {

    public static void main(String[] args) {
        ThisKeyword obj = new ThisKeyword();
        obj.sample(56);
        obj.display();
    }
}


