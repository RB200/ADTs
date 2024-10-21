/*
    Ryan Beaulieu
    Mr. Berniker
    8/30/2024
    DownhillMazes
    
    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/
/*
    Ryan Beaulieu
    Mr. Berniker
    8/28/2024
    SolveMazeDFS

    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/

import java.io.File;
import java.util.Scanner;


public class DownhillMazes{
    // Cell class, takes 3 parameters (row, col, value)
    public static class Cell {
        private int r;
        private int c;
        private int value;
        private boolean tried;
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
        public boolean getTried(){return this.tried;}
        public void setTried(){this.tried = true;}
        public String toString() {
            return "(" + this.r + "," + this.c + ")";
        }
    }
    static Cell[][] maze;
    static AdvCSStack<Cell> stk = new AdvCSStack<>();
    private static final int TRIED = 7;
    private static Cell startingPos;
    private static Cell endingPos;
    // read the maze using a Scanner
    private static void readMaze() throws Exception {
        Scanner scan = new Scanner(new File("maze2.txt")); // instantiate the scanner
        int numRows = scan.nextInt();
        int numCols = scan.nextInt();

        maze = new Cell[numRows][numCols];
        String s;
        for(int r = 0; r < maze.length; r++){
            for(int c = 0; c < maze[0].length;c++){
                s = scan.next();
                if(s.equals("S")){
                    startingPos = new Cell(r,c,9);
                    maze[r][c] = new Cell(r,c,9);
                }
                else if(s.equals("X")){
                    endingPos = new Cell(r,c,0);
                    maze[r][c] = new Cell(r,c,0);
                }
                else{
                    maze[r][c] = new Cell(r,c,Integer.parseInt(s));
                }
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

    }

    // Checks if a move is valid, takes 2 parameters (row, col)
    // returns false if move is invalid, and true if move is valid
    private static boolean isValidMove(int r, int c, Cell curPos){
        // make sure we're in bounds
        if((r >= maze.length) || (r < 0) || (c >= maze[0].length) || (c < 0)) return false;

        // if the spot we're trying to move to less than

        if(maze[r][c].getValue() > curPos.getValue()){
            return false;
        }

        // if we've been to this spot before
        return !maze[r][c].getTried();
    }
    // Solves maze
    private static void solveMaze(){
        boolean mazeSolved = false; // initially the maze is unsolved

        Cell currentPos = startingPos;
        stk.push(currentPos);

        while (!mazeSolved){
        //for(int i = 0; i < 25; i++){
            int currentRow = currentPos.getRow();
            int currentCol = currentPos.getCol();

            // Can I move up?
            if(isValidMove(currentRow-1,currentCol,currentPos)){
                int val = maze[currentRow-1][currentCol].getValue();
                stk.push(new Cell(currentRow-1,currentCol,val));
            }
            // Can I move right?
            else if(isValidMove(currentRow,currentCol+1,currentPos)){
                int val = maze[currentRow][currentCol+1].getValue();
                stk.push(new Cell(currentRow,currentCol+1,val)); // Add move to stack
            }
            // Can I move left?
            else if(isValidMove(currentRow,currentCol-1,currentPos)){
                int val = maze[currentRow][currentCol-1].getValue();
                stk.push(new Cell(currentRow,currentCol-1,val));
            }
            // Can I move down?
            else if(isValidMove(currentRow+1, currentCol,currentPos)){
                int val = maze[currentRow+1][currentCol].getValue();
                stk.push(new Cell(currentRow+1,currentCol,val));
            }




            // Backtrack
            else{
                if(!stk.isEmpty()) stk.pop();
            }

            // The current position has been tried
            maze[currentRow][currentCol].setTried();

            // our current position is the last element in the stack
            if(!stk.isEmpty()) currentPos = stk.peek();

            // Is the maze solved?
            if((currentPos.getRow() == endingPos.getRow()) && (currentPos.getCol() == endingPos.getCol())){
                mazeSolved = true;
            }
            System.out.println(mazeSolved);
        }
        System.out.println();
        System.out.println("Correct path:");
        System.out.println(stk);
    }


    // main method
    public static void main(String[] args) throws Exception{
        // read and print the maze
        readMaze();
        printMaze();
        System.out.println(startingPos);
        // solve maze
        solveMaze();
        for(int r = 0; r < maze.length; r++){
            for(int c = 0; c < maze[0].length; c++){
                if((r == startingPos.getRow()) && (c == startingPos.getCol())){
                    System.out.print("S");
                }
                else if(maze[r][c].getTried()){
                    System.out.print("*");
                }

                else{
                    if((r == endingPos.getRow()) && (c == endingPos.getCol())){
                        System.out.print("X");
                    }
                    else{
                        System.out.print("#");

                    }
                }
            }
            System.out.println();
        }
    }

}

