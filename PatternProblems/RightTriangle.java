package PatternProblems;

public class RightTriangle {
    public static void main(String[] args){
        int n=5;
        
        for(int row=1;row<=n;row++){
             // For each row, print stars equal to the row number
             
            for(int col=1;col<=row;col++) {
                 System.out.print("* ");

            }    
            System.out.println();
        }
        
           
        }
    }

    

