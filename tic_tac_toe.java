import java.util.Scanner;
/*
Rules for Tic-Tac-Toe

=> The game is played on a grid that's 3 squares by 3 squares.
=> You are X , your friend (or the computer in this case) is O . Players take turns putting their marks in empty squares.
=> The first player to get 3 of her marks in a row (up, down, across, or diagonally) is the winner.
=> When all 9 squares are full, the game is over. If no player has 3 marks in a row, the game ends in a tie.

 */
public class tic_tac_toe{
    public static void main(String[] args){
        char[][] array = {{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};

        Scanner input = new Scanner(System.in);
        int i;

        for(i =1;i<6;i++){
            System.out.println("\nPlayer 1 :");
            System.out.print("\nEnter the Row : ");
            int row1 = input.nextInt() - 1;

            System.out.print("Enter the column : ");
            int column1 = input.nextInt() - 1;

            if (row1 < 0 || row1 > 2 || column1 < 0 || column1 > 2 || array[row1][column1] != ' ') {
                System.out.println("Invalid move. Try again.");
                continue;
            }
            array[row1][column1] = 'X';

            System.out.println("\n-------------------\n|  "+array[0][0]+"  |  "+array[1][0]+"  |  "+array[2][0]+"  |\n-------------------\n|  "+array[0][1]+"  |  "+array[1][1]+"  |  "+array[2][1]+"  |\n-------------------\n|  "+array[0][2]+"  |  "+array[1][2]+"  |  "+array[2][2]+"  |\n-------------------");

            if(i != 5){
                System.out.println("\nPlayer 2 :");
                System.out.print("\nEnter the Row : ");
                int row2 = input.nextInt() - 1;

                System.out.print("Enter the column : ");
                int column2 = input.nextInt() - 1;

                if (row2 < 0 || row2 > 2 || column2 < 0 || column2 > 2 || array[row2][column2] != ' ') {
                    System.out.println("Invalid move. Try again.");
                    continue;
                }

                array[row2][column2] = 'O';

                System.out.println("\n-------------------\n|  "+array[0][0]+"  |  "+array[1][0]+"  |  "+array[2][0]+"  |\n-------------------\n|  "+array[0][1]+"  |  "+array[1][1]+"  |  "+array[2][1]+"  |\n-------------------\n|  "+array[0][2]+"  |  "+array[1][2]+"  |  "+array[2][2]+"  |\n-------------------");
            }
            else{
                continue;
            }
        }

        if(array[0][0] == array[1][0] && array[1][0] == array[2][0]){
            System.out.println("Player "+array[1][0]+" won");
        } else if(array[0][1] == array[1][1] && array[1][1] == array[2][1]){
            System.out.println("Player "+array[1][1]+" won");
        } else if(array[0][2] == array[1][2] && array[1][2] == array[2][2]){
            System.out.println("Player "+array[1][2]+" won");
        } else if(array[0][0] == array[0][1] && array[0][1] == array[0][2]){
            System.out.println("Player "+array[0][1]+" won");
        } else if(array[1][0] == array[1][1] && array[1][1] == array[1][2]){
            System.out.println("Player "+array[1][1]+" won");
        } else if(array[2][0] == array[2][1] && array[2][1] == array[2][2]){
            System.out.println("Player "+array[2][1]+" won");
        } else if(array[0][0] == array[1][1] && array[1][1] == array[2][2]){
            System.out.println("Player "+array[1][1]+" won");
        } else if(array[0][2] == array[1][1] && array[1][1] == array[2][0]){
            System.out.println("Player "+array[1][1]+" won");
        } else{
            System.out.println("Match Draw :)");
        }
    }
}

