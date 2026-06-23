package likelion.todo.domain.todo.dto;

import likelion.todo.domain.todo.entity.Todo;
import java.time.LocalDateTime;

public record TodoResponseDTO(
        Long id,
        LocalDateTime date,
        String content,
        boolean isChecked,
        String emoji,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static TodoResponseDTO from(Todo todo) {
        return new TodoResponseDTO(
                todo.getId(),
                todo.getDate(),
                todo.getContent(),
                todo.isChecked(),
                todo.getEmoji(),
                todo.getCreatedAt(),
                todo.getUpdatedAt()
        );
    }
}