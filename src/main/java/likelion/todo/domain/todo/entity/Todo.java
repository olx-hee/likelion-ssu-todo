package likelion.todo.domain.todo.entity;


import jakarta.persistence.*;
import likelion.todo.domain.member.entity.Member;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column
    private LocalDateTime date;

    @Column(name = "is_checked")
    private Boolean isChecked;

    @Column(length = 20)
    private String emoji;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @Builder
    public Todo(String content, LocalDateTime date, Boolean isChecked, String emoji, Member member) {
        this.content = content;
        this.date = date;
        this.isChecked = isChecked;
        this.emoji = emoji;
        this.member = member;
    }

}
