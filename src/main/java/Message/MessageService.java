package Message;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;


    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    private static final Logger logger = LoggerFactory.getLogger(MessageService.class);


    public Mono<Message> createMessage(Message message) {
        Message entity = new Message(
                null,
                message.message(),
                LocalDateTime.now(),
                true
        );

        logger.info("New message generated: {}", entity); {
            Message savedMessage = messageRepository.saveMessage(entity);
            return Mono.just(savedMessage);
        }
    }

    public Mono<Integer> getMessage(Long id) {
        int hour = messageRepository.getMessageCreationHour(id);
        return Mono.just(hour);
    }

    public Flux<Message> getAllMessages() {
        List<Message> data = messageRepository.getMessages();
        return Flux.fromIterable(data);
    }
}
