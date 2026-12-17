package inheritance_homework;

// 1. Parent and Child
class Parent {
    public void showMessage() {
        System.out.println("Hello Parent class");
    }
}

class Child extends Parent {
    @Override
    public void showMessage() {
        super.showMessage();
        System.out.println("Hello Child class");
    }
}

// 2. SuperClass and SubClass
class SuperClass {
    String message = "Hello SuperClass class";
}

class SubClass extends SuperClass {
    String message = "Hello SubClass class";

    public void printMessages() {
        System.out.println(this.message);
        System.out.println(super.message);
    }
}

// 3. Car and Truck
class Car {
    private int passengerCount;
    private char engineType;

    public Car(int passengerCount, char engineType) {
        setPassengerCount(passengerCount);
        setEngineType(engineType);
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public void setPassengerCount(int passengerCount) {
        if (passengerCount >= 2) {
            this.passengerCount = passengerCount;
        }
    }

    public char getEngineType() {
        return engineType;
    }

    public void setEngineType(char engineType) {
        if (Character.isLetter(engineType)) {
            this.engineType = engineType;
        }
    }
}

class Truck extends Car {
    private int capacity;

    public Truck(int passengerCount, char engineType) {
        this(passengerCount, engineType, 0);
    }

    public Truck(int passengerCount, char engineType, int capacity) {
        super(passengerCount, engineType);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity >= 0) {
            this.capacity = capacity;
        }
    }
}

public class Inheritance {
    public static void main(String[] args) {
        // 1. Parent and Child
        Child child = new Child();
        child.showMessage();

        // 2. SuperClass and SubClass
        SubClass sub = new SubClass();
        sub.printMessages();

        // 3. Car and Truck
        Truck truck = new Truck(4, 'd');
        System.out.println("Passengers: " + truck.getPassengerCount());
        System.out.println("Engine type: " + truck.getEngineType());
        System.out.println("Capacity: " + truck.getCapacity());
    }
}
