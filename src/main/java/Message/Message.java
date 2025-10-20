package Message;

import java.time.LocalDateTime;

public record Message(Long id, String message, LocalDateTime createdAt) {
}
