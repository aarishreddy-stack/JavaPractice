class A {
    public void MethAB() {
        System.out.println("I am Method of Class A");
    }
}

class B extends A {
    public void MethB() {
        System.out.println("I am Method of Class B");
    }

    @Override
    public void MethA() {
        System.out.println("I am an Overridden Method of Class B");
    }
}

class C extends B {

}

public class main {
    public static void main(String[] args) {
        C a = new C();
        a.MethA();
    }
}
