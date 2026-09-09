package creational.factoryMethod;

/**
 * Broken down into
 *
 * Product - interface
 * Concrete Product, which inherits from the interface
 * AbstractCreator, creates abstraction of product class to be used
 * ConcreteCreator, inherits from abstract creator, and uses concrete product to call abstracted products
 */

interface Product{
    void use();
}

class ConcreteManufacturerA implements Product{

    @Override
    public void use() {
        System.out.println("Nike: Creates Trainers");
    }
}

class ConcreteManufacturerB implements Product{

    @Override
    public void use(){
        System.out.println("Adidas: Creates Trainers");
    }
}

abstract class AbstractCreator{
     public abstract Product productStand();

     public void createProductStand(){
         Product product = productStand();
     }
}

class ConcreteShopA extends AbstractCreator{

    @Override
    public Product productStand() {
        return new ConcreteManufacturerA();
    }
}

class ConcreteShopB extends AbstractCreator{

    @Override
    public Product productStand() {
        return new ConcreteManufacturerB();
    }
}

public class ProductManufacturer {

    public static void main(String[] args) {
        AbstractCreator jdSports = new ConcreteShopA();
        jdSports.productStand(); //abstract method call
        jdSports.createProductStand();
    }

}
