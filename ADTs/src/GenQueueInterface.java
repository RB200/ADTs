public interface GenQueueInterface<T> {
    void add(T t);

    // remove the topmost element from the stack
    T remove();

    // return the topmost element
    T peek();

    // check if the stack is empty
    boolean isEmpty();
}
