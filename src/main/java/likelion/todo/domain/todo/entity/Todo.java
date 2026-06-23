package likelion.todo.domain.todo.entity;

import jakarta.persistence.*;
import likelion.todo.domain.member.entity.Member;
import likelion.todo.global.entity.BaseEntity; // BaseEntity 임포트
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
// BaseEntity에 이미 @EntityListeners가 있으므로 여기서는 제거합니다.
public class Todo extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column
    private LocalDateTime date;

    @Column(name = "is_checked", nullable = false)
    private boolean isChecked;

    @Column(length = 20)
    private String emoji;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    // createdAt, updatedAt 필드는 BaseEntity를 상속받으므로 제거했습니다.

    @Builder
    public Todo(String content, LocalDateTime date, Member member) {
        this.content = content;
        this.date = date;
        this.member = member;
        this.isChecked = false;
    }

    public void updateContent(String content, LocalDateTime date) {
        this.content = content;
        this.date = date;
    }

    public void updateEmoji(String emoji) {
        this.emoji = emoji;
    }

    public void toggleCheck() {
        this.isChecked = !this.isChecked;
    }
}