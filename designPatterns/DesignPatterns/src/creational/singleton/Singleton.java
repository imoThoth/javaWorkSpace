package creational.singleton;


import java.io.ObjectStreamException;
import java.io.Serializable;

/**
 * Allows for an object to only be created once
 * Negative - Object is created as soon as the class is loaded into the JVM
 *            Could lead to a waste of memory
 */
class EagerSingleton{
    public static EagerSingleton esc = new EagerSingleton();

    private EagerSingleton() {

    }

    public static EagerSingleton getInstance(){
        return esc;
    }
}

/**
 * Fixes the issues in Eager creational.singleton
 * Ensures that only a single version of the object is created
 * Ensures the class only creates the object when the createInstance method is called
 * The solution has a problem though, it is not thread safe
 * If thread 1, access the class and the object is null then goes to sleep
 * thread 2, then access the object which is null and creates a new object
 * thread 1 can continue from its step, and create another object, as thread 1 thinks the object is null
 */
class EagerAdvancedSingleton{
    public static EagerAdvancedSingleton eagerSingleton = null;

    private EagerAdvancedSingleton(){}

    private EagerAdvancedSingleton createInstance(){
        if(eagerSingleton == null){
            eagerSingleton = new EagerAdvancedSingleton();
        }
        return eagerSingleton;
    }
}

/**
 * Ensures that no matter how many threads the object can only be created once
 */
class SynchronizedSingleton{
    private static SynchronizedSingleton singleton;

    private SynchronizedSingleton(){}

    public synchronized SynchronizedSingleton createInstance(){
        if(singleton == null){
            singleton = new SynchronizedSingleton();
        }
        return singleton;
    }
}

/**
 * Uses double check locking to reduce the amount of time the synchronized keyword is used
 */
class DoubleCheckSynchronizedSingleton{
    private static DoubleCheckSynchronizedSingleton dcss;

    private DoubleCheckSynchronizedSingleton(){}

    public DoubleCheckSynchronizedSingleton createInstance(){
        if(dcss == null){
            synchronized (DoubleCheckSynchronizedSingleton.class){
                if(dcss == null){
                    dcss = new DoubleCheckSynchronizedSingleton();
                }
            }
        }
        return dcss;
    }
}

/**
 * The creational.singleton pattern can also be broken in certain cases -:
 *  Class is Serializable
 *  Class is clonable
 *  Class is created using Reflection
 *  Class is loaded by multiple class loaders
 *
 *  This class shows how to protect from this cases
 */
class UltimateSingletonTechnique implements Serializable {

    private static final long serialVersionUID = -1093810940935189395L;
    private static UltimateSingletonTechnique ust = new UltimateSingletonTechnique();

    private UltimateSingletonTechnique(){
        if(ust != null){
            throw new IllegalArgumentException("Class has already created object");
        }
    }

    public static UltimateSingletonTechnique getInstance(){
        return ust;
    }

    private Object readResolve() throws ObjectStreamException{
        return ust;
    }

    private Object writeReplace() throws ObjectStreamException{
        return ust;
    }

    public Object clone() throws CloneNotSupportedException{
        throw new CloneNotSupportedException("Singleton Class, Cannot Be Cloned");
    }

    private static Class getClass(String className) throws ClassNotFoundException{
        ClassLoader classLoader= Thread.currentThread().getContextClassLoader();
        if(classLoader == null)
            classLoader = UltimateSingletonTechnique.class.getClassLoader();

        return (classLoader.loadClass(className));
    }
}

/**
 * Create creational.singleton class using enums
 * implicitly static and final... values cannot be changed once created
 */
class SingletonEnums{
    public enum SingleEnum{
        SINGLE_ENUM;
    }
}

public class Singleton {
}
