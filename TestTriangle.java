import java.util.Scanner;

// test program for the Triangle class
public class TestTriangle {

    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);

        // get the three sides from the user
        System.out.print("Enter side 1: ");
        double s1 = scnr.nextDouble();

        System.out.print("Enter side 2: ");
        double s2 = scnr.nextDouble();

        System.out.print("Enter side 3: ");
        double s3 = scnr.nextDouble();

        // get color and filled
        System.out.print("Enter a color: ");
        String color = scnr.next();

        System.out.print("Filled? (true or false): ");
        boolean filled = scnr.nextBoolean();

        // make the triangle object
        Triangle t = new Triangle(s1, s2, s3);

        // setColor and setFilled come from GeometricObject
        t.setColor(color);
        t.setFilled(filled);

        // print everything out
        System.out.println("\n" + t.toString());
        System.out.println("Area: " + t.getArea());
        System.out.println("Perimeter: " + t.getPerimeter());
        System.out.println("Color: " + t.getColor());
        System.out.println("Filled: " + t.isFilled());

        scnr.close();
    }
}
```

---

## Sample run
```
Enter side 1: 3.0
Enter side 2: 4.0
Enter side 3: 5.0
Enter a color: blue
Filled? (true or false): false

Triangle: side1 = 3.0 side2 = 4.0 side3 = 5.0
Area: 6.0
Perimeter: 12.0
Color: blue
Filled: false
