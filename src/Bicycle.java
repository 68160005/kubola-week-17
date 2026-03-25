public class Bicycle implements Vehicle {
    int speed;
    public void changeGear(int n){
    }
    public void speedUp(int increment){
        speed = speed + increment;
    }
    public void applyBrakes(int decrement){
        speed = speed - decrement;
    }
    public void printStates() {
        System.out.println("speed: " + speed);
    }
}
