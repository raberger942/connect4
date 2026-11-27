public class ConnectFour{
    boolean full = true;
    int[][] game = new int[6][7];

    public ConnectFour(){ // sets up the board

        for (int i = 0; i < 6; i++) { 
            for (int k = 0; k < 7; k++) {
                game[i][k] = 0;
            }
        }
    }

    public boolean makeMove(int col, int p) {
        if (col < 0 || col > 6) {
            return false;
        }
        for (int i = 5; i >= 0; i--) {
            if (game[i][col] == 0) {
                 game[i][col] = p;
                return true;
            }
        }
        return false;
    }
    
    public void printBoard(){
        IO.println("1 2 3 4 5 6 7");
        for (int i = 0; i < 6; i++) {
            for (int k = 0; k < 7; k++) {
                if (game[i][k] == 0) {
                    IO.print(".");
                } else if (game[i][k] == 1) {
                    IO.print("X");
                } else if (game[i][k] == 2) {
                    IO.print("O");
                }
                if (k != 6) {
                    IO.print(" ");
                }
            }
            if (i != 5) {
                IO.println();
            }
        }
    }
    
    public String winCondition(){
        //Horizontal win
        full = true;
        for (int i = 0; i < 6; i++) {
            for (int k = 0; k < 4; k++) {
                if (game[i][k] == game[i][k + 1] && game[i][k] == game[i][k + 2] 
                    && game[i][k] == game[i][k + 3]) {
                    if (game[i][k] == 1) {
                        return "Player 1 Wins!";
                    } else if (game[i][k] == 2) {
                        return "Player 2 Wins!";
                    }
                }
            }
        }

        // vertical
        for (int i = 0; i < 3; i++) {
            for (int k = 0; k < 7; k++) {
                if (game[i][k] == game[i + 1][k] && game[i][k] == game[i + 2][k] 
                    && game[i][k] == game[i + 3][k]) {
                    if (game[i][k] == 1) {
                        return "Player 1 Wins!";
                    } else if (game[i][k] == 2) {
                        return "Player 2 Wins!";
                    }
                }
            }
        }
        //diagnol down
        for (int i = 0; i < 3; i++) {
            for (int k = 0; k < 4; k++) {
                if (game[i][k] == game[i + 1][k + 1] && game[i][k] == game[i + 2][k + 2] 
                    && game[i][k] == game[i + 3][k + 3]) {
                    if (game[i][k] == 1) {
                        return "Player 1 Wins!";
                    } else if (game[i][k] == 2) {
                        return "Player 2 Wins!";
                    }
                }
            }
        }

            //diagnol up
        for (int i = 5; i >= 3; i--) {
            for (int k = 0; k < 4; k++) {
                if (game[i][k] == game[i - 1][k + 1] && game[i][k] == game[i - 2][k + 2] 
                    && game[i][k] == game[i - 3][k + 3]) {
                    if (game[i][k] == 1) {
                        return "Player 1 Wins!";
                    } else if (game[i][k] == 2) {
                        return "Player 2 Wins!";
                    }
                }
            }
        }
            
        for (int i = 0; i < 6; i++) {
            for (int k = 0; k < 7; k++) {
                if (game[i][k] == 0) {
                    full = false;
                }
            }
        }

        if (full) {
             return "Game Ends in a Draw!";
        }

        return "";
    }
}