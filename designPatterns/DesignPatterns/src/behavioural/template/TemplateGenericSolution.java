package behavioural.template;

abstract class TemplateClass{

    public final void templateMethod(){
        stepOne();
        stepTwo();
        stepThree();
    }

    protected abstract void stepOne();
    protected abstract void stepTwo();
    protected  void stepThree(){
        System.out.println("Default Implementation");
    }
}

class ConcreteClass extends TemplateClass{

    @Override
    protected void stepOne() {
        System.out.println("Create Object");
    }

    @Override
    protected void stepTwo() {
        System.out.println("Manipulate Object");
    }
}

class ConcreteClassB extends TemplateClass{

    @Override
    protected void stepOne() {
        System.out.println("Create Object");
    }

    @Override
    protected void stepTwo() {
        System.out.println("Add Object ");
    }

    @Override
    protected void stepThree() {
        System.out.println("Close Object");
    }
}

public class TemplateGenericSolution {

    public static void main(String[] args) {
        TemplateClass bluePrint = new ConcreteClass();
        TemplateClass advBluePrint = new ConcreteClassB();

        bluePrint.templateMethod();

        advBluePrint.templateMethod();
    }



}
