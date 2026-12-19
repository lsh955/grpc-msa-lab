package io.github.lsh955.grpcmsalab.memberservice.mapper;

import io.github.lsh955.grpcmsalab.memberservice.domain.MemberEntity;
import org.apache.ibatis.annotations.Mapper;

import java.util.Optional;

@Mapper
public interface MemberMapper {

    // 회원 단건 조회
    Optional<MemberEntity> findById(Long memberId);

}
