import java.io.IOException;
import java.net.ConnectException;
import java.net.Socket;
import java.util.Scanner;

/**
 * The type Client.
 *
 * @author Erfanm5152
 * @version 0.1
 */
public class Client {
    // socket of connection between server & client
    private Socket socket;
    // scanner of System.in
    private Scanner keyboard;
    // receive thread
    private Runnable receive;
    // send thread
    private Runnable send;

    /**
     * Instantiates a new Client.
     */
    public Client() {
        keyboard = new Scanner(System.in);
        System.out.println("Enter the server port:");
        if (!keyboard.hasNextLine()) {
            return;
        }
        try {
            int port = Integer.parseInt(keyboard.nextLine().strip());
            this.socket = new Socket("127.0.0.1", port);
            System.out.println("Connected to the server.");
            receive = new Receive(socket, this);
            send = new Send(socket, this);
        } catch (IllegalArgumentException e) {
            System.err.println("Enter a valid port number.");
        } catch (ConnectException e) {
            System.err.println("Could not connect. Start the server and check the port.");
        } catch (IOException e) {
            System.err.println("Could not open the connection: " + e.getMessage());
        }
    }

    /**
     * Start.
     */
    public void start() {
        if (receive == null || send == null) {
            return;
        }
        new Thread(receive).start();
        Thread sender = new Thread(send);
        sender.setDaemon(true);
        sender.start();
    }

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        new Client().start();
    }

    /**
     * Gets socket.
     *
     * @return the socket
     */
    public Socket getSocket() {
        return socket;
    }

    /**
     * Gets keyboard.
     *
     * @return the keyboard
     */
    public Scanner getKeyboard() {
        return keyboard;
    }


    /**
     * Gets receive.
     *
     * @return the receive
     */
    public Runnable getReceive() {
        return receive;
    }

    /**
     * Gets send.
     *
     * @return the send
     */
    public Runnable getSend() {
        return send;
    }

    /**
     * Send exit.
     */
    public void sendExit() {
        ((Send) send).stop();
    }

    /**
     * Close socket.
     */
    public void closeSocket() {
        try {
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
