import java.util.ArrayList;

class RowCheck{
    private int[][] z;
    public boolean checkRows(int[][] z){
        this.z = z;
    }
    
    public boolean checkRows(){
        boolean Rowvalid = true;
        for (int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                int x = sudoku[i][j];
                for(int row = j + 1; row <= 8; row++){
                    if(x == sudoku[i][row]){
                        Rowvalid = false;
                    }
                }
            }
        }
        return Rowvalid;
    }
}


class ColCheck{
    private int[][] z;
    public boolean checkColumns(int[][] z){
        this.z = z;
    }
    
    public boolean checkCols(){
        boolean Colvalid = true;
        for (int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                int x = sudoku[i][j];
                for(int column = j + 1; column <= 8; column++){
                    if(x == sudoku[i][column]){
                        Colvalid = false;
                    }
                }
            }
        }
        return Colvalid;
    }
}

class ThreeCheck{
    private int[][] z;
    public boolean checkThree(int[][] z){
        this.z = z;
    }
    
    public boolean checkThree(){
        booelan threevalid = true;
        for (int i = 0; i < 9; i+=3){
            for(int j = 0; j < 9; j+=3){
                ArrayList<Integer> numbers = new ArrayList<>();
                for(int row = 0; row < 3; row++){
                    for(int col = 0; col < 3; col++){
                        int x = sudoku[i+row][col+j];
                        
                        if(numbers.indexOf(x) >= 0){
                            threevalid = false;
                        } else {
                            numbers.add(x);
                        }
                    }
                }
            }
        }
        return threevalid;
    }
}

public class MyClass {
  public static void main(String args[]) {
    int[][] sudoku = {
        {5, 3, 4, 6, 7, 8, 9, 1, 2},
        {6, 7, 2, 1, 9, 5, 3, 4, 8},
        {1, 9, 8, 3, 4, 2, 5, 6, 7},
        {8, 5, 9, 7, 6, 1, 4, 2, 3},
        {4, 2, 6, 8, 5, 3, 7, 9, 1},
        {7, 1, 3, 9, 2, 4, 8, 5, 6},
        {9, 6, 1, 5, 3, 7, 2, 8, 4},
        {2, 8, 7, 4, 1, 9, 6, 3, 5},
        {3, 4, 5, 2, 8, 6, 1, 7, 7}
    };
    
    for (int i = 0; i < 9; i++){
        for(int j = 0; j < 9; j++){
            System.out.print(sudoku[i][j] + " ");
        }
        System.out.println();
    }
    
    RowChecker x = new RowChecker(sudoku);
    boolean Rowvalid = x.checkRows();
    
    ColChecker y = new ColChecker(sudoku);
    boolean Colvalid = y.checkRows();
    
    ThreeChecker z = new ThreeChecker(sudoku);
    boolean threevalid = z.checkThree();
    
    
    if(Rowvalid){
        System.out.println("Rows are valid");
    } else {
        System.out.println("Rows are not valid");
    }
    
    if(Colvalid){
        System.out.println("Columans are valid");
    } else {
        System.out.println("Columns are not valid");
    }
    
    if(threevalid){
        System.out.println("3x3 is valid");
    } else {
        System.out.println("3x3 is not valid");
    }
    
  }
}
