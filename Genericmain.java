package javaassignment;
public class Genericmain{
    public static void main(String[] args) {
        // Create a pool of StringBuilder objects (size = 3)
        GenericObjectpool<StringBuilder> pool = new GenericObjectpool<>(3, StringBuilder::new);
        Runnable task = () -> {
            try {
                // Borrow an object
                StringBuilder sb = pool.borrowObject();
                System.out.println(Thread.currentThread().getName() + " borrowed object: " + sb);
                // Simulate work
                sb.append("Used by ").append(Thread.currentThread().getName());
                System.out.println(Thread.currentThread().getName() + " working: " + sb);
                // Clear and return object
                sb.setLength(0);
                pool.returnObject(sb);
                System.out.println(Thread.currentThread().getName() + " returned object");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };
        // Run 5 threads
        for (int i = 1; i <= 5; i++) {
            new Thread(task, "Thread-" + i).start();
        }
    }
}

