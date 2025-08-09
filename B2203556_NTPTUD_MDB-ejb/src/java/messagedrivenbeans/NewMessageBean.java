package messagedrivenbeans;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.TextMessage;
import singleton.SentMessage;

@MessageDriven(activationConfig = {
    @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "b2203556_mdb_dr"),
    @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "javax.jms.Queue")
})
public class NewMessageBean implements MessageListener {

    public NewMessageBean() {
    }

    @Override
    public void onMessage(Message message) {
        TextMessage textMessage = (TextMessage) message;
        try {
            String email = textMessage.getStringProperty("email");
            String chuongTrinh = textMessage.getStringProperty("chuongTrinh");
            System.out.println("Sinh viên " + email + " vừa yêu cầu thông tin chương trình " + chuongTrinh);
            ArrayList<HashMap<String, String>> sentMessage = SentMessage.getSentMessage();
            HashMap<String, String> newMessage = new HashMap<>();
            newMessage.put("email", email);
            newMessage.put("chuongTrinh", chuongTrinh);
            sentMessage.add(newMessage);
        } catch (JMSException ex) {
            Logger.getLogger(NewMessageBean.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
