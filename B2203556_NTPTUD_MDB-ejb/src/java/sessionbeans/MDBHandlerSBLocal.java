package sessionbeans;

import java.util.ArrayList;
import java.util.HashMap;
import javax.ejb.Local;

@Local
public interface MDBHandlerSBLocal {

    ArrayList<HashMap<String, String>> getSentMessage();

    void sendMessage(String email, String chuongTrinh);
}
