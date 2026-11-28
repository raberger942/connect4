import java.net.*;
import java.io.*;

public class ConnectFourClient {

    public static void main(String[] args) {

        try {

            String server =
                IO.readln("Enter Server IP Address: "); // creates the server for p2 to connect to
            Socket socket =
                new Socket(serverIP, 5050);
            IO.println("Connected!");

            ObjectOutputStream oos =
                new ObjectOutputStream(socket.getOutputStream()); // objects to read and write to the game
            ObjectInputStream ois =
                new ObjectInputStream(socket.getInputStream());

            ConnectFour game = new ConnectFour();
            
            while (true) {

                game.printBoard(); //prints the board
                IO.println();

                int move;

                while (true) { // this block forces p1 to make a valid move

                    move = Integer.parseInt(
                        IO.readln("Player 1 (X) - Choose a column (1-7): ")
                    );

                    move--;

                    if (game.makeMove(move, 1)) {
                        break;
                    }

                    IO.println("Invalid Move");
                }

                out.writeObject(move); // sends the move to the game
                out.flush();

                String result = game.winCondition(); // checks if the game has ended
                if (!result.equals("")) {

                    game.printBoard();
                    IO.println(result);

                    break;
                }

                IO.println("Waiting for opponent..."); // takes the move for p2 then has the game make it
                int opponentMove = (Integer) in.readObject();
                game.makeMove(opponentMove, 2);

                result = game.winCondition();  // checks if the game ended
                if (!result.equals("")) {

                    game.printBoard();
                    IO.println(result);

                    break;
                }
            }

            in.close();
            out.close();
            socket.close();
            serverSocket.close();

        }
        catch (Exception e) {

            e.printStackTrace();
        }
    }
}