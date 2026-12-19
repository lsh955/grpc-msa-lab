package io.github.lsh955.grpcmsalab.memberservice.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// MEMBER 테이블 한 행을 담는 객체
@Getter // 조회 결과를 외부에서 바꿀 수 없도록.
@NoArgsConstructor
public class MemberEntity {

    private Long memberId;  // PK
    private String name;
    private String email;
    private String status;  // STATUS: 'ACTIVE' / 'INACTIVE'
    private LocalDateTime createdAt;

}
