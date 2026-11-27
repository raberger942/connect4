import java.net.*;
import java.io.*;

public class ConnectFourClient {

    public static void main(String[] args) {

        try {

            String server =
                IO.readln("Enter Server IP Address: ");

            Socket socket =
                new Socket(serverIP, 5050);

            IO.println("Connected!");

            ObjectOutputStream oos =
                new ObjectOutputStream(socket.getOutputStream());

            ObjectInputStream ois =
                new ObjectInputStream(socket.getInputStream());

            ConnectFour game = new ConnectFour();while (true) {

                game.printBoard();
                IO.println();

                int move;

                while (true) {

                    move = Integer.parseInt(
                        IO.readln("Player 1 (X) - Choose a column (1-7): ")
                    );

                    move--;

                    if (game.makeMove(move, 1)) {
                        break;
                    }

                    IO.println("Invalid Move");
                }

                out.writeObject(move);
                out.flush();

                String result = game.winCondition();

                if (!result.equals("")) {

                    game.printBoard();
                    IO.println(result);

                    break;
                }

                IO.println("Waiting for opponent...");

                int opponentMove = (Integer) in.readObject();

                game.makeMove(opponentMove, 2);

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
            serverSocket.close();

        }
        catch (Exception e) {

            e.printStackTrace();
        }
    }
}