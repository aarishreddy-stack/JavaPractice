class Phone {
    public void On() {
        System.out.println("Turning On the Phone");
    }

    public void Greet() {
        System.out.println("This is a phone");
    }
}

class SmartPhone extends Phone {
    public void On() {
        System.out.println("Turning On the Smartphone");
    }

    public void PlayMusic() {
        System.out.println("Smartphone is playing music");
    }
}

public class Main {
    public static void main(String[] args) {
        // Phone ph1 = new Phone();
        // Phone ph1 = new SmartPhone(); - Allowed
        // SmartPhone ph1 = new Phone(); - NOT Allowed

        Phone ph1 = new SmartPhone();

        ph1.On();
        ph1.Greet();
    }
}


abstract class Parent {
    public void Add() {
        System.out.println(2+5);
    }

    abstract void Greet();
}

class Child extends Parent {
    void Greet() {
        System.out.print("Hello");
    }
}

public class Main {
    public static void main(String[] args) {
        Child c = new Child();
        c.Greet();
    }
}
