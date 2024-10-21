/*
    Ryan Beaulieu
    Mr. Berniker
    9/25/2024
    AdvCSLL
    
    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/

public class AdvCSLL<T> {
    LLNode head,tail;
    class LLNode{
        T data;
        LLNode next;
        public LLNode(T t, LLNode next){
            this.data = t;
            this.next = next;
        }
        public String toString(){
            return this.data + " ---> " + this.next;
        }
    }
    public AdvCSLL(){ // constructor
        head = null;
        tail = null;

    }
    public void add(T t){
        if(head == null){
            head = new LLNode(t,null);
            tail = head;
        }
        else{
            tail.next = new LLNode(t,null);
            tail = tail.next;
        }
    }
    public void remove(T t) {
        LLNode temp = head;
        LLNode prev = null;

        if (head != null) {
            while (temp.data != null) {
                if (temp.data.equals(t)) {
                    if (prev == null) {
                        head = temp.next;
                    } else {
                        prev.next = temp.next;
                    }
                    break;
                }
                if (temp.next == null) {
                    break;
                }
                prev = temp;
                temp = temp.next;
            }
        }
    }
    public T removeFirst(){
        LLNode temp = head;
        head = head.next;
        return temp.data;
    }
    public boolean contains(T t){
        if(head != null){
            LLNode temp = head;
            if(temp.data.equals(t) || tail.data.equals(t)){
                return true;
            }
            while(temp.next != null){
                if(temp.data.equals(t)){
                    return true;
                }
                temp = temp.next;

            }
        }

        return false;
    }
    public void clear(){
        head = null;
        tail = null;
    }
    public boolean isEmpty(){
        return (head == null);

    }
    public String toString(){
        String out = "";
        out += head;
        return out;
    }
}
