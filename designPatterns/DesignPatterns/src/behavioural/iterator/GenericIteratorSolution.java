package behavioural.iterator;

import java.util.Arrays;
import java.util.List;

/**
 * Create an interface for the iterator
 * @param <T>
 */
interface Iterator<T>{
    boolean hasNext();
    T next();
}

/**
 * Create interface for the collection
 * @param <T>
 */
interface Collection<T>{
    Iterator<T> createIterator();
}

/**
 * Implement the Iterator to contain methods to move and check position
 * @param <T>
 */
class ConcreteIterator<T> implements Iterator<T>{

    private List<T> items;
    private int position;

    public ConcreteIterator(List<T> items){
        this.items = items;
        this.position = 0;
    }

    @Override
    public boolean hasNext() {
        return position < items.size();
    }

    @Override
    public T next() {
        return items.get(position++);
    }
}

/**
 * Implement collection using iterator
 * @param <T>
 */
class ConcreteCollection<T> implements Collection<T>{

    private List<T> items;

    public ConcreteCollection(List<T> items){
        this.items = items;
    }

    @Override
    public Iterator<T> createIterator() {
        return new ConcreteIterator<>(items);
    }
}

public class GenericIteratorSolution {

    public static void main(String[] args) {
        List<String> items = Arrays.asList("Items 1", "Items 2", "Items 3");
        Collection<String> collections = new ConcreteCollection<>(items);
        Iterator<String> iterator = collections.createIterator();

        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
}
