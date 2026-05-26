import java.util.*;

class Maze{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the dimentions for the matrix: ");
        int n = sc.nextInt();

        char [][] matrix = new char[n][n];
        
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[i].length; j++){
                matrix[i][j] = '0';
            }
        }

        System.out.println("Enter the position of the adventurer: ");
        int Ax = sc.nextInt();
        int Ay = sc.nextInt();

        matrix[Ax][Ay] = 'A';

        System.out.println("Enter the position of the destination: ");
        int Dx = sc.nextInt();
        int Dy = sc.nextInt();

        matrix[Dx][Dy] = 'D';

        System.out.println("\nMATRIX!");

        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[i].length; j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println("");
        }

        int shortestPath = findShortestPath(Ax, Ay, Dx, Dy);

        static int findShortestPath(Ax, Ay, Dx, Dy){
            
        }



    }
}