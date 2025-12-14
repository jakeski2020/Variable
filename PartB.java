//had trouble figuring out how to do this. added the object obj so that the method could be called on directly. 
import java.util.Scanner;

public class PartB {

    double smallest(double x, double y, double z) {
        if (x <= y && x <= z) return x;
        if (y <= x && y <= z) return y;
        return z;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter three numbers: ");
        double a = in.nextDouble();
        double b = in.nextDouble();
        double c = in.nextDouble();

        PartB obj = new PartB();
        System.out.println("Smallest: " + obj.smallest(a, b, c));

        in.close();
    }
}

    

