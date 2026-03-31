
// Triangle class for exercise 11.1
// extends GeometricObject so i dont have to rewrite color and filled stuff
public class Triangle extends GeometricObject {

    // three sides, default is 1.0 like the assignment says
    private double side1 = 1.0;
    private double side2 = 1.0;
    private double side3 = 1.0;

    // default constructor, just uses the 1.0 defaults above
    public Triangle() {
    }

    // this one lets you set the sides when you make the object
    public Triangle(double side1, double side2, double side3) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    // getters for each side
    public double getSide1() {
        return side1;
    }

    public double getSide2() {
        return side2;
    }

    public double getSide3() {
        return side3;
    }

    // used herons formula here, we learned this in math
    // basically s is the semi perimeter then you plug it in
    @Override
    public double getArea() {
        double s = (side1 + side2 + side3) / 2;
        double area = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
        return area;
    }

    // perimeter is just all sides added together
    @Override
    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    // toString format from the assignment instructions
    @Override
    public String toString() {
        return "Triangle: side1 = " + side1 + " side2 = " + side2
                + " side3 = " + side3;
    }
}
