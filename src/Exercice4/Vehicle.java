package Exercice4;
class TooFastException extends Exception {
    public TooFastException(int speed) {
        super("This is an exception of type TooFastException. Speed involved: " + speed);
    }
}

public class Vehicle {
    public Vehicle() {}

    public void testSpeed(int speed) throws TooFastException {
        if (speed > 90) {
            throw new TooFastException(speed);
        } else {
            System.out.println("Speed is OK: " + speed);
        }
    }

    public static void main(String[] args) {
        Vehicle myCar = new Vehicle();
        try {
            myCar.testSpeed(85);
            myCar.testSpeed(110);
        } catch (TooFastException e) {
            e.printStackTrace(); 
        }
    }
}