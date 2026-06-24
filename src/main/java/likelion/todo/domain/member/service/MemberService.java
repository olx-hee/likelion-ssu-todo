package likelion.todo.domain.member.service;

import likelion.todo.domain.member.dto.MemberLoginRequestDTO;
import likelion.todo.domain.member.dto.MemberRegisterRequestDTO;
import likelion.todo.domain.member.dto.MemberRegisterResponesDTO;
import likelion.todo.domain.member.entity.Member;
import likelion.todo.domain.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    @Transactional
    public MemberRegisterResponesDTO registerMember(MemberRegisterRequestDTO req){
        if(memberRepository.findByUsername(req.username()).isPresent()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "이미 존재하는 아이디입니다.");
        }

        Member member = Member.builder()
                .username(req.username())
                .password(req.password())
                .build();

        memberRepository.save(member);

        return new MemberRegisterResponesDTO(member.getId());
    }

    public Long login(MemberLoginRequestDTO req) {
        // 1. DB에서 아이디로 회원 찾기
        Member member = memberRepository.findByUsername(req.username())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "가입되지 않은 아이디입니다."));

        // 2. 비밀번호가 맞는지 확인하기
        if (!member.getPassword().equals(req.password())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "비밀번호가 일치하지 않습니다.");
        }

        // 3. 아이디도 있고 비밀번호도 맞다면? 로그인 성공! (여기서는 임시로 Member ID를 반환합니다)
        return member.getId();
    }
}
