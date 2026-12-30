package Test;

public class FountainPen extends Pen{
    void ChangeNib(){
        System.out.println("Changing the nib of the pen");
    }

    void write() {
        System.out.println("Writing with the fountain pen");
    }

    void refill() {
        System.out.println("Refilling the fountain pen");
    }
}
