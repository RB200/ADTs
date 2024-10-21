public class TestStack {
    public static void main(String[] args){
        AdvCSStack<Integer> stack = new AdvCSStack<Integer>();
        System.out.println(stack.isEmpty()); // true
        stack.push(123456);
        stack.push(789101);
        System.out.println(stack.peek()); // 789101
        stack.pop();
        System.out.println(stack.peek()); // 123456

        AdvCSStack<String> stack2 = new AdvCSStack<String>();
        stack2.push("Hello");
        stack2.push("world!");
        System.out.println(stack2.peek()); // world!
        System.out.println("--------");
        AdvCSStack<Integer> stack3 = new AdvCSStack<>();
        for(int i = 0; i < 100; i+=20){
            stack3.push(i);
        }
        System.out.print(stack3);
        System.out.println("--------");

    }

}
