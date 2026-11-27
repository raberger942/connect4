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

            ConnectFour game = new ConnectFour();
        }
    }
}