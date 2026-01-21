import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char[][] b = new char[3][3];
        char p = 'X';
        int moves = 0;
        boolean win = false;

        
        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++)
                b[i][j] = '-';

        System.out.println("tic tac toe");
        System.out.println("player X and O");
        System.out.println("enter row col (0 to 2)");

        while(moves < 9 && !win) {

           
            for(int i=0;i<3;i++) {
                for(int j=0;j<3;j++) {
                    System.out.print(b[i][j] + " ");
                }
                System.out.println();
            }

            System.out.println("turn " + p);
            int r = sc.nextInt();
            int c = sc.nextInt();

            
            if(r<0 || r>2 || c<0 || c>2 || b[r][c] != '-') {
                System.out.println("wrong move try again");
                continue;
            }

            b[r][c] = p;
            moves++;

            
            for(int i=0;i<3;i++)
                if(b[i][0]==p && b[i][1]==p && b[i][2]==p)
                    win = true;

           
            for(int j=0;j<3;j++)
                if(b[0][j]==p && b[1][j]==p && b[2][j]==p)
                    win = true;

        
            if(b[0][0]==p && b[1][1]==p && b[2][2]==p)
                win = true;

            if(b[0][2]==p && b[1][1]==p && b[2][0]==p)
                win = true;

            if(win) {
                System.out.println("player " + p + " wins");
                break;
            }

            p = (p=='X') ? 'O' : 'X';
        }

        if(!win)
            System.out.println("draw");
    }
}

