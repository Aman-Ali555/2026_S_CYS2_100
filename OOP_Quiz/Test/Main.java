package Test;

public class Main {
    public static void main(String[] args) {
        FountainPen fp = new FountainPen();
        fp.ChangeNib();
        fp.write();
        fp.refill();
    }
}

