package behavioural.iterator;

class Shape{
    private int id;
    private String name;

    public Shape(int id, String name){
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Shape{" +
                "id=" + id +
                ", Shape ='" + name + '\'' +
                '}';
    }
}

class ShapeStorage{
    private Shape[] shapes = new Shape[5];
    private int index;

    public void addShape(String name){
        int i = index++;
        shapes[i] = new Shape(i, name);
    }

    public Shape[] getShape(){
        return shapes;
    }
}

class ShapeIterator implements Iterator<Shape>{
    private Shape[] shapes;
    private int pointer;

    public ShapeIterator(Shape[] shapes){
        this.shapes = shapes;
    }

    @Override
    public boolean hasNext() {
        if(pointer >= shapes.length || shapes[pointer] == null){
            return false;
        }
        return true;
    }

    @Override
    public Shape next() {
        return shapes[pointer++];
    }

    public void remove() {
        if(pointer <=0 )
            throw new IllegalStateException("Illegal position");
        if(shapes[pointer-1] != null){
            for (int i= pointer-1; i<(shapes.length-1);i++){
                shapes[i] = shapes[i+1];
            }
            shapes[shapes.length-1] = null;
        }
    }
}

public class TestIteratorPattern {

    public static void main(String[] args) {
        ShapeStorage storage = new ShapeStorage();
        storage.addShape("Polygon");
        storage.addShape("Hexagon");
        storage.addShape("Circle");
        storage.addShape("Rectangle");
        storage.addShape("Square");

        ShapeIterator iterator = new ShapeIterator(storage.getShape());
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
        System.out.println("Apply removing while iterating...");
        iterator = new ShapeIterator(storage.getShape());
        while(iterator.hasNext()){
            System.out.println(iterator.next());
            iterator.remove();
        }
    }
}
