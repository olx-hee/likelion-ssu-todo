package likelion.todo.domain.todo.service;

import likelion.todo.domain.member.entity.Member;
import likelion.todo.domain.member.repository.MemberRepository;
import likelion.todo.domain.todo.dto.*;
import likelion.todo.domain.todo.entity.Todo;
import likelion.todo.domain.todo.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TodoService {

    private final TodoRepository todoRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public TodoResponseDTO createTodo(Long memberId, TodoCreateRequestDTO request) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다."));

        Todo todo = Todo.builder()
                .member(member)
                .date(request.date())
                .content(request.content())
                .build();

        Todo savedTodo = todoRepository.save(todo);
        return TodoResponseDTO.from(savedTodo);
    }

    public List<TodoResponseDTO> getAllTodos(Long memberId) {
        return todoRepository.findByMemberId(memberId).stream()
                .map(TodoResponseDTO::from)
                .collect(Collectors.toList());
    }

    public List<TodoResponseDTO> getDailyTodos(Long memberId, int month, int day) {
        return todoRepository.findByMemberIdAndMonthAndDay(memberId, month, day).stream()
                .map(TodoResponseDTO::from)
                .collect(Collectors.toList());
    }

    @Transactional
    public TodoResponseDTO updateTodo(Long memberId, Long todoId, TodoUpdateRequestDTO request) {
        Todo todo = validateAndGetTodo(memberId, todoId);
        todo.updateContent(request.content(), request.date());
        return TodoResponseDTO.from(todo);
    }

    @Transactional
    public void deleteTodo(Long memberId, Long todoId) {
        Todo todo = validateAndGetTodo(memberId, todoId);
        todoRepository.delete(todo);
    }

    @Transactional
    public TodoResponseDTO reviewTodo(Long memberId, Long todoId, TodoReviewRequestDTO request) {
        Todo todo = validateAndGetTodo(memberId, todoId);
        todo.updateEmoji(request.emoji());
        return TodoResponseDTO.from(todo);
    }

    @Transactional
    public TodoResponseDTO toggleTodoCheck(Long memberId, Long todoId) {
        Todo todo = validateAndGetTodo(memberId, todoId);
        todo.toggleCheck();
        return TodoResponseDTO.from(todo);
    }

    private Todo validateAndGetTodo(Long memberId, Long todoId) {
        Todo todo = todoRepository.findById(todoId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 투두입니다."));

        if (!todo.getMember().getId().equals(memberId)) {
            throw new IllegalArgumentException("해당 투두에 대한 권한이 없습니다.");
        }
        return todo;
    }
}