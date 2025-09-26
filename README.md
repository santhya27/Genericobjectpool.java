To design and implement a Generic Object Pool in Java that manages a set of reusable objects. The pool should be thread-safe, ensuring that multiple threads can acquire and release objects concurrently without conflicts. This improves performance by reusing objects instead of creating and destroying them repeatedly.

OUTPUT:

Thread-1 borrowed object: 
Thread-1 working: Used by Thread-1
Thread-2 borrowed object: 
Thread-2 working: Used by Thread-2
Thread-3 borrowed object: 
Thread-3 working: Used by Thread-3
Thread-1 returned object
Thread-4 borrowed object: 
Thread-4 working: Used by Thread-4
Thread-2 returned object
Thread-5 borrowed object: 
Thread-5 working: Used by Thread-5
Thread-3 returned object
Thread-4 returned object
Thread-5 returned object
