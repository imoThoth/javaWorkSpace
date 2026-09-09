package creational.factoryMethod;

interface Employee{
    void work();
}

class Developer implements Employee{

    @Override
    public void work() {
        System.out.println("Develop Piece of Code");
    }
}

class Designer implements Employee{

    @Override
    public void work() {
        System.out.println("Design Infrastructure and System Relationship");
    }
}

abstract class AddEmployeeToSystem{
    public abstract Employee completedOnBoarding();

    public void addToSystem(){
        Employee employee = completedOnBoarding();
        employee.work();
    }
}

class DeveloperHiringManager extends AddEmployeeToSystem{

    @Override
    public Employee completedOnBoarding() {
        return new Developer();
    }
}

class DesignerHiringManager extends AddEmployeeToSystem{

    @Override
    public Employee completedOnBoarding() {
        return new Designer();
    }
}

public class RealLifeExample {

    public static void main(String[] args) {
        AddEmployeeToSystem johnTheDeveloper = new DeveloperHiringManager();
        johnTheDeveloper.completedOnBoarding(); //Creates a new employee of developer

        AddEmployeeToSystem katieDesigner = new DesignerHiringManager();
        katieDesigner.completedOnBoarding();
        katieDesigner.addToSystem();


    }
}
