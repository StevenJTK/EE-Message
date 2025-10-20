package Message;

import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

@Repository
public class MessageRepository {

    private List<Message> messages = new ArrayList<Message>();

    public Message saveMessage(Message message) {
        messages.add(message);
        return message;
    }

    public Message getMessage(Long id) {
        for (Message message : messages) {
            if (Objects.equals(message.id(), id))
                return message;

        }
        System.out.println("Message does not exist.");
        return null;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public Integer getMessageCreationHour(Long id) {
        Message message = getMessage(id);
        if(message != null) {
            return message.createdAt().getHour();
        } else {
            System.out.println("Message does not exist.");
            return null;
        }
    }
}
