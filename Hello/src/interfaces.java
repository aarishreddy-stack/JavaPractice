interface Bike {
    void ApplyBrakes(int preasure);
}

interface Speakers {
    void IncreaseVolume(int incVolTo );
}

class Yamaha implements Bike, Speakers {
    public void ApplyBrakes(int preasure) {
        System.out.println(preasure + "%" + " Brakes Applied");
    }

    public void IncreaseVolume(int incVolTo) {
        System.out.println("Volume increased to " + incVolTo + "%");
    }
}

public class Main {
    public static void main(String[] args) {
        Yamaha y = new Yamaha();
        y.ApplyBrakes(89);
        y.IncreaseVolume(55);
    }
}
