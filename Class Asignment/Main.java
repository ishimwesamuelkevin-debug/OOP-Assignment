
public class Main {
    public static void main(String[] args) {

        BankAccount account1 = new BankAccount();

        account1.deposit(5000);
        account1.withdraw(500);
        account1.Details("0102030405", "Ishimwe Kevin");


        
        Rectangle rectangle1 = new Rectangle();

        Rectangle rectangle2 = new Rectangle(5);

        Rectangle rectangle3 = new Rectangle(6, 4);

        System.out.println("Area: " + rectangle3.area());

        System.out.println("Perimeter: " + rectangle3.perimeter());

        rectangle3.scale(2);

        System.out.println("New Area: " + rectangle3.area());

        rectangle3.scale(2, 3);

        System.out.println("Final Area: " + rectangle3.area());



        Student student1 = new Student("Kevin", 22, 15);

        System.out.println("Student Name: " + student1.getName());
        System.out.println("Student Age: " + student1.getAge());
        System.out.println("Student Grade: " + student1.getGrade());

        if (student1.isPassing()) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }



        Employee emp = new Employee("John", 400000);

        Manager manager = new Manager("Kevin", 500000, 100000);

        Intern intern = new Intern("David", 200000);

        emp.describe();

        manager.describe();

        intern.describe();



        Circle circle = new Circle(7);

        Square square = new Square(5);

        Triangle triangle = new Triangle(8, 4);

        System.out.println(circle.name() + ": " + circle.area());

        System.out.println(square.name() + ": " + square.area());

        System.out.println(triangle.name() + ": " + triangle.area());

        Shape biggest = largest(new Shape[]{circle, square, triangle});

        System.out.println("Largest shape: " + biggest.name());

        System.out.println("Largest area: " + biggest.area());
    }

    public static Shape largest(Shape[] shapes) {

        /*It will also work with shape classes created in the future, 
        as long as they extend Shape and override area() correctly. 
        The method calls area() on each object, and Java uses the correct overridden version at runtime. 
        This is an example of polymorphism. 
        */

        if (shapes == null || shapes.length == 0) {
            return null;
        }

        Shape biggest = shapes[0];

        for (int i = 1; i < shapes.length; i++) {

            if (shapes[i].area() > biggest.area()) {
                biggest = shapes[i];
            }
        }

        return biggest;
    }

    }


