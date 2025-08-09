package singleton;

import java.util.ArrayList;
import java.util.HashMap;

public class SentMessage {

    private static ArrayList<HashMap<String, String>> sentMessage;

    public static ArrayList<HashMap<String, String>> getSentMessage() {
        if (sentMessage == null) {
            sentMessage = new ArrayList<>();
        }
        return sentMessage;
    }
}
