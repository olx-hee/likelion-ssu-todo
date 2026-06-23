package likelion.todo.domain.todo.controller;

import likelion.todo.domain.todo.dto.*;
import likelion.todo.domain.todo.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members/{member_id}/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    // 1. 투두 작성
    @PostMapping
    public ResponseEntity<TodoResponseDTO> createTodo(
            @PathVariable("member_id") Long memberId,
            @RequestBody TodoCreateRequestDTO request) {
        TodoResponseDTO response = todoService.createTodo(memberId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 2. 전체 투두리스트 조회
    @GetMapping
    public ResponseEntity<List<TodoResponseDTO>> getAllTodos(
            @PathVariable("member_id") Long memberId) {
        List<TodoResponseDTO> response = todoService.getAllTodos(memberId);
        return ResponseEntity.ok(response);
    }

    // 3. 날짜별 투두리스트 조회
    @GetMapping("/daily")
    public ResponseEntity<List<TodoResponseDTO>> getDailyTodos(
            @PathVariable("member_id") Long memberId,
            @RequestParam("month") int month,
            @RequestParam("day") int day) {
        List<TodoResponseDTO> response = todoService.getDailyTodos(memberId, month, day);
        return ResponseEntity.ok(response);
    }

    // 4. 투두 수정
    @PatchMapping("/{todo_id}")
    public ResponseEntity<TodoResponseDTO> updateTodo(
            @PathVariable("member_id") Long memberId,
            @PathVariable("todo_id") Long todoId,
            @RequestBody TodoUpdateRequestDTO request) {
        TodoResponseDTO response = todoService.updateTodo(memberId, todoId, request);
        return ResponseEntity.ok(response);
    }

    // 5. 투두 삭제
    @DeleteMapping("/{todo_id}")
    public ResponseEntity<Void> deleteTodo(
            @PathVariable("member_id") Long memberId,
            @PathVariable("todo_id") Long todoId) {
        todoService.deleteTodo(memberId, todoId);
        return ResponseEntity.noContent().build();
    }

    // 6. 투두 리뷰
    @PatchMapping("/{todo_id}/reviews")
    public ResponseEntity<TodoResponseDTO> reviewTodo(
            @PathVariable("member_id") Long memberId,
            @PathVariable("todo_id") Long todoId,
            @RequestBody TodoReviewRequestDTO request) {
        TodoResponseDTO response = todoService.reviewTodo(memberId, todoId, request);
        return ResponseEntity.ok(response);
    }

    // 7. 투두 완료 토글
    @PatchMapping("/{todo_id}/check")
    public ResponseEntity<TodoResponseDTO> toggleTodoCheck(
            @PathVariable("member_id") Long memberId,
            @PathVariable("todo_id") Long todoId) {
        TodoResponseDTO response = todoService.toggleTodoCheck(memberId, todoId);
        return ResponseEntity.ok(response);
    }
}