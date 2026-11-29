import java.net.*;
import java.io.*;
import java.util.Scanner;
public class ConnectFourServer {

    public static void main(String[] args) {
        
        try { 
            
            File stats = new File("ConnectFourStats.txt");

            if(!stats.exists()){ // creates the stats file if there is no stats file
                PrintWriter w = new PrintWriter(stats);

                w.println("P1 Wins = 0");
                w.println("P2 Wins = 0");
                w.println("Draws = 0");

                w.close();
            }

            Scanner scan = new Scanner(stats); // gets the wins for each user
            int p1w = Integer.parseInt(scan.nextLine().split("= ")[1]);
            int p2w = Integer.parseInt(scan.nextLine().split("= ")[1]);
            int draws = Integer.parseInt(scan.nextLine().split("= ")[1]);
            scan.close();

            IO.println("Current Stats"); //prints the stats to the terminal
            IO.println("-------------");
            IO.println("P1 Wins: "+p1w);
            IO.println("P2 Wins: "+p2w);
            IO.println("Draws: "+draws);

            ServerSocket serverSocket = // creates the server
                new ServerSocket(5050);

            IO.println("Waiting for client...");

            Socket socket = serverSocket.accept();

            IO.println("Client Connected!");

            ObjectOutputStream out =
                new ObjectOutputStream(socket.getOutputStream());

            ObjectInputStream in =
                new ObjectInputStream(socket.getInputStream());

            ConnectFour game = new ConnectFour();

            while (true) {

                game.printBoard();
                IO.println();

                int move;

                // Server move
                while (true) {

                    move = Integer.parseInt(IO.readln("Player 1 (X) - Choose a column (1-7): "));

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

                    if (result.equals("Player 1 Wins!")) {
                        p1w++;
                    }
                    else if (result.equals("Player 2 Wins!")) {
                        p2w++;
                    }
                    else {
                        draws++;
                    }

                    break;
                }
                // gets the move from p2 then sends it to the game
                IO.println("Waiting for opponent...");

                int opponentMove =
                    (Integer) in.readObject();

                game.makeMove(opponentMove, 2);

                result = game.winCondition();

                if (!result.equals("")) { // checks if the game ends or not

                    game.printBoard();
                    IO.println(result);

                    if (result.equals("Player 1 Wins!")) {
                        p1w++;
                    }
                    else if (result.equals("Player 2 Wins!")) {
                        p2w++;
                    }
                    else {
                        draws++;
                    }

                    break;
                }
            }

            // Saves updated stats
            PrintWriter w2 = new PrintWriter(stats);

            w2.println("P1 Wins = " + p1w);
            w2.println("P2 Wins = " + p2w);
            w2.println("Draws = " + draws);

            w2.close();
            in.close();
            out.close();
            socket.close();
            serverSocket.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}