public class Lab17_1 {
    public static void main (String[] args) {
        Bicycle bicycle = new Bicycle();
        bicycle.changeGear(2);
        bicycle.speedUp(3);
        bicycle.applyBrakes(1);
        System.out.println("Bicycle present state :");
        bicycle.printStates();

        MotorBike bike = new MotorBike();
        bike.changeGear(1);
        bike.speedUp(4);
        bike.applyBrakes(3);
        System.out.println("MotorBike present state :");
        bike.printStates();

        Vehicle v = new Bicycle();
        v.speedUp(5);
        v.applyBrakes(2);
        System.out.println("Vehicle present state :");
        v.printStates();
    }
}
