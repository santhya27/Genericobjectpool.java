package javaassignment;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
// Generic Object Pool Class
public class GenericObjectpool<T> {
    private final BlockingQueue<T> pool;
    // Constructor
    public GenericObjectpool(int size, ObjectFactory<T> factory) {
        pool = new ArrayBlockingQueue<>(size);
        for (int i = 0; i < size; i++) {
            pool.add(factory.createObject());
        }
    }
    // Acquire object from pool
    public T borrowObject() throws InterruptedException {
        return pool.take();  // waits if empty
    }

    // Return object to pool
    public void returnObject(T obj) {
        if (obj != null) {
            pool.offer(obj);  // adds back to pool
        }
    }
    // Factory interface for object creation
    public interface ObjectFactory<T> {
        T createObject();
    }
}



