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

            Scanner scan = new Scanner(stats); // scanner used to get the stats
            int p1w = Integer.parseInt(scan.nextLine().split("= ")[1]); // player 1 wins
            int p2w = Integer.parseInt(scan.nextLine().split("= ")[1]); // player 2 wins
            int draws = Integer.parseInt(scan.nextLine().split("= ")[1]); / draws
            scan.close();

            IO.println("Current Stats"); //prints the stats to the terminal
            IO.println("-------------");
            IO.println("P1 Wins: "+p1w);
            IO.println("P2 Wins: "+p2w);
            IO.println("Draws: "+draws);

            ServerSocket serverSocket = // creates the server
                new ServerSocket(5050);

            IO.println("Waiting for client...");

            Socket socket = serverSocket.accept(); // accepts the connection to p2

            IO.println("Client Connected!");

            ObjectOutputStream out =
                new ObjectOutputStream(socket.getOutputStream()); // objects used to write to the game

            ObjectInputStream in =
                new ObjectInputStream(socket.getInputStream()); // object used to read stuf from users

            ConnectFour game = new ConnectFour();

            while (true) {

                game.printBoard(); // pritns the board
                IO.println();

                int move;

                // forces p1 to make a valid move
                while (true) {

                    move = Integer.parseInt(IO.readln("Player 1 (X) - Choose a column (1-7): "));

                    move--;

                    if (game.makeMove(move, 1)) {
                        break;
                    }

                    IO.println("Invalid Move");
                }

                out.writeObject(move); // sends the move to the game
                out.flush();

                String result = game.winCondition(); 

                if (!result.equals("")) { // gets whether the game ends or not and if it needs to increment the stats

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

            w2.close(); // closes all of the objects needed to make the code work
            in.close();
            out.close();
            socket.close();
            serverSocket.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}