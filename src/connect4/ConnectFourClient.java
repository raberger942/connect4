import java.net.*;
import java.io.*;

public class ConnectFourClient {

    public static void main(String[] args) {

        try {

            String serverIP =
                IO.readln("Enter Server IP Address: "); // gets the IP from p2
            Socket socket =
                new Socket(serverIP, 5050); // sets of the connection to p1
            IO.println("Connected!");

            ObjectOutputStream out = 
                new ObjectOutputStream(socket.getOutputStream()); //objects to read and write for the players
            ObjectInputStream in =
                new ObjectInputStream(socket.getInputStream());

            ConnectFour game = new ConnectFour();

            while (true) {

                IO.println("Waiting for Player 1...");

                int opponentMove = (Integer) in.readObject(); // gets the move for player 1

                game.makeMove(opponentMove, 1); // makes the move for player 1

                game.printBoard();
                IO.println(); // waits for player 1 to make a move then prints the board

                String result = game.winCondition();

                if (!result.equals("")) { // continues game if there is no winner

                    IO.println(result);
                    break;
                }
                int move;

                while (true) { // this block forces p2 to make a valid move

                    move = Integer.parseInt(
                        IO.readln("Player 2 (O) - Choose a column (1-7): ")
                    );

                    move--;

                    if (game.makeMove(move, 2)) {
                        break;
                    }

                    IO.println("Invalid Move");
                }

                out.writeObject(move); // sends the move to the game
                out.flush();

                result = game.winCondition(); // checks if the game has finished or if it needs to continue
                if (!result.equals("")) {

                    game.printBoard();
                    IO.println(result);

                    break;
                }
            }

            in.close(); // closes all of the objects for the client
            out.close();
            socket.close();

           } catch (Exception e) {

            e.printStackTrace();
        }
    }
}