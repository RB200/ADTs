/*
    Ryan Beaulieu
    8/21/24
    GenStackInterface
    A generic stack interface
    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
 */
public interface GenStackInterface<T> {
    // add an element to the stack
    void push(T t);

    // remove the topmost element from the stack
    T pop();

    // return the topmost element
    T peek();

    // check if the stack is empty
    boolean isEmpty();
}