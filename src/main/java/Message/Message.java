package Message;

import java.time.LocalDateTime;

/*
/ Theory Answer for Assignment 5.5
/ Implementing manual/hardcoded values can cause errors, such as errors
/ occurring due to timezones. Solution: Allowing servers to generate timestamps.
/ You could possibly use UTC as its meant to be a coordinated time zone (Thanks Elder Scrolls Online)
*/

public record Message(Long id, String message, LocalDateTime createdAt, boolean pinned) {
}
