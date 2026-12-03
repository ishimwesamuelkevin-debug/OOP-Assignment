/* A constructor is a special part of a class used to initialize a new object. 
Two differences are: 
1.a constructor has the same name as its class, while an ordinary method can have any valid method name; 
2.a constructor has no return type, not even void, while an ordinary method declares a return type or void.
 */

public class Rectangle {
    double width;
    double height;

    Rectangle() {
        this(1.0, 1.0);
    }

    Rectangle(double side) {
        this(side, side);
    }

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    double area() {
        double Area = width * height;
        return Area;
    }


    double perimeter() {
        double Perimeter = 2 * (width + height);
        return Perimeter ;
    }

    void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    void scale(double fx, double fy) {
        width *= fx;
        height *= fy;
    }
}