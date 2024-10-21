/*
    Ryan Beaulieu
    Mr. Berniker
    10/14/2024
    AdvCSBinTree
    
    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/
public class AdvCSBinTree<T>{
    private BinTreeNode<T> root;
    private static class BinTreeNode<T>{
        BinTreeNode<T> left,right;
        int key;
        T value;
        public BinTreeNode(int key, T value){
            left = null;
            right = null;
            this.key = key;
            this.value = value;
        }
        public String toString(){

            return key + "";
        }
    }
    public void add(int key, T value){
        BinTreeNode<T> node = new BinTreeNode<>(key, value);
        BinTreeNode<T> temp = root;
        if(root == null){
            root = node;
        }
        else{
            boolean inserted = false;
            while(!inserted){
                if(temp.key >= key){
                    if(temp.left == null) {
                        temp.left = node;
                        inserted = true;
                    }
                    else{
                        temp = temp.left;
                    }
                }
                else{
                    if(temp.right == null){
                        temp.right = node;
                        inserted = true;
                    }
                    else{
                        temp = temp.right;
                    }
                }
            }
        }

    }
    public void traverse(){
        inOrder(root);
    }
    private void inOrder(BinTreeNode<T> node){
        if(node == null){
            return;
        }
        inOrder(node.left);
        System.out.print(node + " ");
        inOrder(node.right);
    }
    public void displayTree(){
        AdvCSStack<BinTreeNode<T>> globalStack = new AdvCSStack<>();
        globalStack.push(root);
        int nBlanks = 32;
        boolean isRowEmpty = false;
        System.out.println("......................................................");
        while (isRowEmpty == false) {
            AdvCSStack<BinTreeNode<T>> localStack = new AdvCSStack<>();
            isRowEmpty = true;

            for (int j = 0; j < nBlanks; j++)
                System.out.print(' ');

            while (globalStack.isEmpty() == false) {
                BinTreeNode<T> temp = (BinTreeNode<T>) globalStack.pop();
                if (temp != null) {
                    System.out.print(temp.key);
                    localStack.push(temp.left);
                    localStack.push(temp.right);

                    if (temp.left != null || temp.right != null)
                        isRowEmpty = false;
                } else {
                    System.out.print("--");
                    localStack.push(null);
                    localStack.push(null);
                }
                for (int j = 0; j < nBlanks * 2 - 2; j++)
                    System.out.print(' ');
            } // end while globalStack not empty
            System.out.println();
            nBlanks /= 2;
            while (localStack.isEmpty() == false)
                globalStack.push(localStack.pop());
        } // end while isRowEmpty is false
        System.out.println("......................................................");
    } // end displayTree()
}
