package io.github.lsh955.grpcmsalab.memberservice.service;

import io.github.lsh955.grpcmsalab.memberservice.domain.MemberEntity;
import io.github.lsh955.grpcmsalab.memberservice.mapper.MemberMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

// 회원 조회
// - gRPC/REST 통신 방식과 무관한 비즈니스 계층
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberQueryService {

    private final MemberMapper memberMapper;

    // 회원 단건 조회
    public Optional<MemberEntity> findMember(long memberId) {
        return memberMapper.findById(memberId);
    }

}
