package Message;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import reactor.core.publisher.Mono;

public class MessageController {

    private final MessageService messageService;


    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public Mono<ResponseEntity<Message>> createMessage(@Valid @RequestBody Message message) {
        return messageService.createMessage(message).map(savedMessage -> ResponseEntity.ok().body(savedMessage));
    }
}
