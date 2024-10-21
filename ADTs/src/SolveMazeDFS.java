/*
    Ryan Beaulieu
    Mr. Berniker
    9/4/2024
    SolveMazeDFS
    
    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;


public class SolveMazeDFS{
    // Cell class, takes 3 parameters (row, col, value)
    public static class Cell {
        private int r;
        private int c;
        private int value;
        public Cell(int r, int c, int value){
            this.r = r;
            this.c = c;
            this.value = value;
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
        public void setValue(int i){this.value = i;}
        public String toString() {
            return "(" + this.r + "," + this.c + ")";
        }
    }
    static Cell[][] maze;
    static AdvCSStack<Cell> stk = new AdvCSStack<>();
    private static final int TRIED = 7;

    // read the maze using a Scanner
    private static void readMaze() throws Exception{
        Scanner scan = new Scanner(new File("maze1.txt")); // instantiate the scanner
        int numRows = scan.nextInt();
        int numCols = scan.nextInt();

        maze = new Cell[numRows][numCols];

        // populate the maze array
        for(int r = 0; r < numRows; r++){
            for(int c = 0; c < numCols; c++){
                maze[r][c] = new Cell(r,c,scan.nextInt());
            }
        }
    }

    // print the maze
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
    private static void solveMaze(){
        boolean mazeSolved = false; // initially the maze is unsolved
        Cell currentPos = new Cell(0,0,1);

        stk.push(currentPos);

        while (!mazeSolved){
            int currentRow = currentPos.getRow();
            int currentCol = currentPos.getCol();

            // Can I move right?
            if(isValidMove(currentRow,currentCol+1)){
                int val = maze[currentRow][currentCol+1].getValue();
                stk.push(new Cell(currentRow,currentCol+1,val)); // Add move to stack
            }

            // Can I move down?
            else if(isValidMove(currentRow+1, currentCol)){
                int val = maze[currentRow+1][currentCol].getValue();
                stk.push(new Cell(currentRow+1,currentCol,val));
            }

            // Can I move left?
            else if(isValidMove(currentRow,currentCol-1)){
                int val = maze[currentRow][currentCol-1].getValue();
                stk.push(new Cell(currentRow,currentCol-1,val));
            }

            // Can I move up?
            else if(isValidMove(currentRow-1,currentCol)){
                int val = maze[currentRow-1][currentCol].getValue();
                stk.push(new Cell(currentRow-1,currentCol,val));
            }
            // Backtrack
            else{
                if(!stk.isEmpty()) stk.pop();
            }

            // The current position has been tried
            maze[currentRow][currentCol].setValue(TRIED);

            // our current position is the last element in the stack
            if(!stk.isEmpty()) currentPos = stk.peek();

            // Is the maze solved?
            if(currentPos.getValue() == 2){
                mazeSolved = true;
            }
        }
    }
    public static void printFinalStack(){
        ArrayList<Cell> arr = new ArrayList<>();

        String out = "";
        while(!(stk.isEmpty())){
            arr.add(0,stk.pop());
        }

        for(int i = 0; i < arr.size(); i++){
            out += arr.get(i) + (i < arr.size()-1 ? ", " : "");
        }
        System.out.println(out);
    }
    // main method

    public static void main(String[] args) throws Exception{
        // read and print the maze
        readMaze();

        printMaze();

        // solve maze
        solveMaze();

        printMaze();
        printFinalStack();
    }

}
