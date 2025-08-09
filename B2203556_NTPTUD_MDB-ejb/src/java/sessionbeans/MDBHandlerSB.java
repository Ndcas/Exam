package sessionbeans;

import java.util.ArrayList;
import java.util.HashMap;
import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.JMSException;
import javax.jms.MessageProducer;
import javax.jms.Queue;
import javax.jms.Session;
import javax.jms.TextMessage;
import singleton.SentMessage;

@Stateless
public class MDBHandlerSB implements MDBHandlerSBLocal {

    @Resource(mappedName = "b2203556_mdb_dr")
    private Queue destinationResource;

    @Resource(mappedName = "b2203556_mdb_cf")
    private ConnectionFactory connectionFactory;

    @Override
    public ArrayList<HashMap<String, String>> getSentMessage() {
        return SentMessage.getSentMessage();
    }

    @Override
    public void sendMessage(String email, String chuongTrinh) {
        Connection connection = null;
        Session session = null;
        MessageProducer producer = null;
        try {
            connection = connectionFactory.createConnection();
            session = connection.createSession();
            producer = session.createProducer(destinationResource);
            TextMessage message = session.createTextMessage();
            message.setText("Yêu cầu chương trình");
            message.setStringProperty("email", email);
            message.setStringProperty("chuongTrinh", chuongTrinh);
            producer.send(message);
        } catch (JMSException ex) {
            System.out.println(ex);
        } finally {
            if (producer != null) {
                try {
                    producer.close();
                } catch (JMSException ex) {
                    System.out.println(ex);
                }
            }
            if (session != null) {
                try {
                    session.close();
                } catch (JMSException ex) {
                    System.out.println(ex);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (JMSException ex) {
                    System.out.println(ex);
                }
            }
        }
    }
}
