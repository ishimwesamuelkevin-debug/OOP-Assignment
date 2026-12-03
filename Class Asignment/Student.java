/* a) Encapsulation means keeping data and the methods that work on it together in a class, 
   while controlling direct access to the data.

 Two benefits are: 
 1.it protects data from being changed incorrectly
 2.it makes the program easier to maintain because changes can be controlled through methods.


 c) Removing the name setter can make the class safer because the name cannot be changed after the object is created.
 This is useful when a student's name should remain fixed. 
 The constructor can still set the name after checking that it is valid.
 */

 public class Student {
    private String name;
    private int age;
    private double grade;

    public Student(String name, int age, double grade) {
        setName(name);
        setAge(age);
        setGrade(grade);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 5 || age > 100) {
            throw new IllegalArgumentException("Age must be between 5 and 100.");
        }
        this.age = age;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        if (grade < 0 || grade > 20) {
            throw new IllegalArgumentException("Grade must be between 0 and 20.");
        }
        this.grade = grade;
    }

    public boolean isPassing() {
        return grade >= 10;
    }
}
