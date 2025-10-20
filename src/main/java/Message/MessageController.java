package Message;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import reactor.core.publisher.Flux;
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

    @GetMapping("/{id}/hour")
    public Mono<ResponseEntity<Integer>> messageHour(@PathVariable Long id) {
        return messageService.getMessage(id).map(hour -> ResponseEntity.ok(hour));
    }
}
