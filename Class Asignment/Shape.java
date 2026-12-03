
/* (a) Method overloading means having methods with the same name but different parameter lists in the same class. 
      It is resolved at compile time. 
Method overriding happens when a subclass provides its own version of an inherited method with the same signature. It is resolved at runtime. 
*/

class Shape {
    public double area() {
        return 0;
    }

    public String name() {
        return "Shape";
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String name() {
        return "Circle";
    }
}

class Square extends Shape {
    private double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public String name() {
        return "Square";
    }
}

class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }

    @Override
    public String name() {
        return "Triangle";
    }


}