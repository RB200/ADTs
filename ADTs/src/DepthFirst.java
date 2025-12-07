import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class DepthFirst {
    static Node tree;
    static class Node{
        char value;
        Node left, right;
        public Node(char value, Node left, Node right){
            this.value = value;
            this.left = left;
            this.right = right;
        }
        public String toString(){
            return "" + value;
        }
    }

    public static void main(String[] args) throws Exception{
        Scanner scan = new Scanner(new File("input.txt"));
        int numSubtrees = scan.nextInt();
        scan.nextLine();
        ArrayList<Node> nodes = new ArrayList<>();
        while(scan.hasNextLine()){
            String line = scan.nextLine();

            nodes.add(new Node(line.charAt(0),new Node(line.charAt(2),null,null),new Node(line.charAt(4),null,null)));
            numSubtrees--;
        }
        for(Node n : nodes){

            System.out.println(n);
        }


        while(nodes.size() > 1){
            for(int i = 0; i < nodes.size();i++){
                for(int j = 1; j < nodes.size(); j++){
                    if(nodes.get(j).left.value == nodes.get(i).value){
                        nodes.get(j).left = nodes.get(i);
                        nodes.remove(i);
                        i--;
                        break;
                    }
                    else if(nodes.get(j).right.value == nodes.get(i).value){
                        nodes.get(j).right = nodes.get(i);
                        nodes.remove(i);
                        i--;
                        break;
                    }
                }
            }
        }
        tree = nodes.get(0);

    }
}
