import java.net.*;
import java.io.*;

public class ConnectFourClient {

    public static void main(String[] args) {

        try {

            String serverIP =
                IO.readln("Enter Server IP Address: ");

            Socket socket =
                new Socket(serverIP, 12345);

            IO.println("Connected!");

            ObjectOutputStream out =
                new ObjectOutputStream(socket.getOutputStream());

            ObjectInputStream in =
                new ObjectInputStream(socket.getInputStream());

            ConnectFour game = new ConnectFour();

            while (true) {

                IO.println("Waiting for Player 1...");

                int opponentMove =
                    (Integer) in.readObject();

                game.makeMove(opponentMove, 1);

                game.printBoard();
                IO.println();

                String result = game.winCondition();

                if (!result.equals("")) {

                    IO.println(result);
                    break;
                }
                int move;

                while (true) {

                    move = Integer.parseInt(
                        IO.readln("Player 2 (O) - Choose a column (1-7): ")
                    );

                    move--;

                    if (game.makeMove(move, 2)) {
                        break;
                    }

                    IO.println("Invalid Move");
                }

                out.writeObject(move);
                out.flush();

                result = game.winCondition();

                if (!result.equals("")) {

                    game.printBoard();
                    IO.println(result);

                    break;
                }
            }

            in.close();
            out.close();
            socket.close();

           } catch (Exception e) {

            e.printStackTrace();
        }
    }
}