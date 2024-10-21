import java.util.ArrayList;
public class AdvCSStack<T> implements GenStackInterface<T>{

    private ArrayList<T> stk;

    public AdvCSStack(){
        stk = new ArrayList<T>();
    }
    // add an element to the stack
    public void push(T t){
        stk.add(t);
    }
    // remove and return the topmost element of the stack
    public T pop(){
        return stk.remove(stk.size()-1);
    }
    // return the topmost element of the stack
    public T peek(){
        return stk.get(stk.size()-1);
    }
    // checks if stack is empty
    public boolean isEmpty(){
        return stk.size() == 0;
    }
    public String toString(){
        String out = "";
        /*for(int i = 0; i < stk.size(); i++){
            out += (stk.get(i) + (i < stk.size()-1 ? (",") : ""));
        }*/
        for(int i = stk.size()-1; i >=0; i--){
            //out += stk.get(i) + (i > 0 ? "\n" : "");
            out += stk.get(i) + "\n";
        }
        return out;
    }
}