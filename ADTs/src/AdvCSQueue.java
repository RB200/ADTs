import java.util.ArrayList;

/*
    Ryan Beaulieu
    Mr. Berniker
    9/4/2024
    AdvCSQueue
    
    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/
public class AdvCSQueue <T> implements GenQueueInterface<T> {
    private ArrayList<T> queue;

    public AdvCSQueue(){
        queue = new ArrayList<T>();
    }

    public void add(T t) {
        queue.add(t);
    }
    public T remove(){
        return queue.remove(0);
    }
    public T peek(){
        return queue.get(0);
    }

    public boolean isEmpty() {
        return queue.size() == 0;
    }
    public String toString(){
        String out = "";
        for(int i = 0; i < queue.size(); i++){
            out += queue.get(i) + ((i < queue.size()-1) ? ", " : " ");
        }
        return out;
    }
}
