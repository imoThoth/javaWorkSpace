package creational.singleton;

class SingletonType{
   private static SingletonType singletonInstance;

   //private constructor ensures no other class can create an object
   private SingletonType(){

   }

   public static SingletonType getInstance(){
       if(singletonInstance == null){
           singletonInstance = new SingletonType();
       }

       return singletonInstance;
   }

   public void showInstance(){
       System.out.println("Instance Number: " + singletonInstance.toString());
   }
}

public class SingletonGenericSolution {

    public static void main(String[] args) {

        SingletonType firstInstance = SingletonType.getInstance();
        SingletonType secondInstance = SingletonType.getInstance();

        System.out.println(firstInstance + " F:S " + secondInstance);
    }
}
