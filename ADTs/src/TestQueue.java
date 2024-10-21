/*
    Ryan Beaulieu
    Mr. Berniker
    9/4/2024
    TestQueue
    
    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/
public class TestQueue {
    public static void main(String[] args) {
        AdvCSQueue<Integer> queue = new AdvCSQueue<Integer>();
        System.out.println(queue.isEmpty()); // true
        queue.add(123456);
        queue.add(789101);
        System.out.println(queue.peek()); // 789101
        queue.remove();
        System.out.println(queue.peek()); // 123456

        queue.add(567890);
        System.out.println("queue");
        System.out.println(queue); // 567890, 123456
    }

}
