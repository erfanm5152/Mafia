import java.util.Scanner;

/**
 * The type Mafia.
 *
 * @author Erfanm5152
 * @version 0.1
 */
public class Mafia extends Person {

    /**
     * Instantiates a new Mafia.
     */
    public Mafia() {
        super(Side.MAFIA);
    }

    @Override
    public String toString() {
        return "Mafia";
    }

    /**
     * for move of the mafia in night.
     */
    @Override
    public void run() {
        Handler temp = getHandler();
        Scanner scanner = temp.getScanner();
        temp.getGameServer().sendMsg("Send one message to your Mafia teammates. Players: " +
                temp.getGameServer().getNames().toString(), temp);
        String msg = scanner.nextLine().strip();
        temp.getGameServer().sendMsgToMafia(temp.getName() + " : " + msg, temp);
        System.out.println(msg + "<------" + toString());
    }
}
