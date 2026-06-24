package likelion.todo.domain.member.controller;

import likelion.todo.domain.member.dto.MemberLoginRequestDTO;
import likelion.todo.domain.member.dto.MemberRegisterRequestDTO;
import likelion.todo.domain.member.dto.MemberRegisterResponesDTO;
import likelion.todo.domain.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/register")
    public ResponseEntity<MemberRegisterResponesDTO> register(@RequestBody MemberRegisterRequestDTO req){
        return ResponseEntity.ok(memberService.registerMember(req));
    }

    @PostMapping("/login")
    public ResponseEntity<Long> login(@RequestBody MemberLoginRequestDTO req) {
        // 방금 Service에 만든 login 메서드를 호출하고, 그 결과(Member ID)를 반환합니다.
        Long memberId = memberService.login(req);
        return ResponseEntity.ok(memberId);
    }

}
