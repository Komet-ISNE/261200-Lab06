interface Flyable {
    void fly();
}

public class Insect implements Flyable {
    public void fly(){
        System.out.println("Insect flying");
    }
}
