/* 
a) A static field belongs to the class itself and is shared by all objects of that class.
   An instance field belongs to each individual object, so every object has its own copy.
   
b) In a constructor, super(...) calls the parent class constructor and must be the first statement.
   In a method, super.methodName() calls a method from the parent class. 
   For example:
    super(name, salary) calls the Employee constructor. 
    super.monthlyPay() calls Employee's monthlyPay method.

e) @Override tells the compiler that the method is meant to replace a method inherited from the parent class. 
   It helps catch mistakes, such as using the wrong method name or parameters.

*/


class Employee {
    protected String name;
    protected double baseSalary;

     Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

     double monthlyPay() {
        return baseSalary;
    }

     void describe() {
        System.out.println(name + ": " + "" + baseSalary + " (Monthly Pay: " + monthlyPay() + ")");
    }
}

class Manager extends Employee {
    private double bonus;

     Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
     double monthlyPay() {
        return super.monthlyPay() + bonus;
    }
}

class Intern extends Employee {
     Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
     double monthlyPay() {
        return baseSalary / 2;
    }
}