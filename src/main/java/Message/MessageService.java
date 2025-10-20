package Message;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class MessageService {

    private final MessageRepository messageRepository;


    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    private static final Logger logger = LoggerFactory.getLogger(MessageService.class);


    public Mono<Message> createMessage(Message message) {
        logger.info("New message generated: {}", message); {
            Message savedMessage = messageRepository.saveMessage(message);
            return Mono.just(savedMessage);
        }
    }
}
