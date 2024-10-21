/*
    Ryan Beaulieu
    Mr. Berniker
    9/11/2024
    SolveMazeBFS

    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/
import java.io.File;
import java.util.Scanner;


public class SolveMazeBFS {
    // Cell class, takes 4 parameters (row, col, value, parent)
    public static class Cell {
        private int r;
        private int c;
        private int value;
        private Cell parent;
        public Cell(int r, int c, int value, Cell parent){
            this.r = r;
            this.c = c;
            this.value = value;
            this.parent = parent;
        }
        public int getRow(){
            return this.r;
        }
        public int getCol(){
            return this.c;
        }
        public int getValue(){
            return this.value;
        }
        public Cell getParent(){return this.parent;}
        public void setValue(int i){this.value = i;}
        public String toString() {
            return "(" + this.r + "," + this.c + ")";
        }
    }
    static Cell[][] maze;
    static AdvCSQueue<Cell> queue = new AdvCSQueue<>();
    private static final int TRIED = 7;

    // read the maze using a Scanner
    private static void readMaze() throws Exception{
        Scanner scan = new Scanner(new File("maze3.txt")); // instantiate the scanner
        int numRows = scan.nextInt();
        int numCols = scan.nextInt();

        maze = new Cell[numRows][numCols];

        // populate the maze array
        for(int r = 0; r < numRows; r++){
            for(int c = 0; c < numCols; c++){
                maze[r][c] = new Cell(r,c,scan.nextInt(),null);
            }
        }
    }
    private static void printMaze(){
        for(Cell[] r : maze){
            for(Cell c : r){
                System.out.print(c.getValue() + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // Checks if a move is valid, takes 2 parameters (row, col)
    // returns false if move is invalid, and true if move is valid
    private static boolean isValidMove(int r, int c){
        // make sure we're in bounds
        if((r >= maze.length) || (r < 0) || (c >= maze[0].length) || (c < 0)) return false;

        // if the spot we're trying to move to is a 0
        if(maze[r][c].getValue() == 0) return false;

        // if we've been to this spot before
        return maze[r][c].getValue() != TRIED;
    }

    // Solves maze
    public static Cell solveMaze(){
        boolean mazeSolved = false;
        Cell currentPos = new Cell(0,0,1,null);
        queue.add(currentPos);

        while(!mazeSolved && !(queue.isEmpty())){

            int currentRow = currentPos.getRow();
            int currentCol = currentPos.getCol();

            queue.remove();

            // Can I move right?
            if(isValidMove(currentRow,currentCol+1)){
                int val = maze[currentRow][currentCol+1].getValue();
                queue.add(new Cell(currentRow,currentCol+1,val,currentPos)); // Add move to stack
            }

            // Can I move down?
            if(isValidMove(currentRow+1, currentCol)){
                int val = maze[currentRow+1][currentCol].getValue();
                queue.add(new Cell(currentRow+1,currentCol,val,currentPos));
            }

            // Can I move left?
            if(isValidMove(currentRow,currentCol-1)){
                int val = maze[currentRow][currentCol-1].getValue();
                queue.add(new Cell(currentRow,currentCol-1,val,currentPos));
            }

            // Can I move up?
            if(isValidMove(currentRow-1,currentCol)){
                int val = maze[currentRow-1][currentCol].getValue();
                queue.add(new Cell(currentRow-1,currentCol,val,currentPos));
            }

            // Set current position as tried and update it
            maze[currentRow][currentCol].setValue(TRIED);
            if(!queue.isEmpty()){currentPos = queue.peek();}



            if(currentPos.getValue() == 2){
                mazeSolved = true;
                return currentPos;
            }
        }
        return null;
    }
    // prints final path
    public static void printFinalPath(Cell endPos){
        String out = "";
        Cell c = endPos;
        out += c;
        while(c.getParent() != null){
            out = c.getParent() + ((c.getParent() == null) ? " " : ", ") + out;
            c = c.getParent();
        }
        System.out.println("OUTPUT: " + out);
    }

    public static void main(String[] args) throws Exception{
        readMaze();
        printMaze();
        Cell c = solveMaze();
        printFinalPath(c);
        printMaze();

    }
}
