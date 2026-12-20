package io.github.lsh955.grpcmsalab.memberservice;

import io.github.lsh955.grpcmsalab.memberservice.domain.MemberEntity;
import io.github.lsh955.grpcmsalab.memberservice.mapper.MemberMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

// 매퍼 단위 테스트
@MybatisTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class MemberMapperTest {

    @Autowired
    private MemberMapper memberMapper;

    @Test
    @DisplayName("존재하는 회원 ID로 조회하면 회원 정보가 반환된다.")
    void findById_exists() {
        Optional<MemberEntity> result = memberMapper.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("김철수");
        assertThat(result.get().getStatus()).isEqualTo("ACTIVE");

    }

    @Test
    @DisplayName("없는 회원 ID로 조회하면 빈 Optional이 반환된다")
    void findById_notExists() {
        assertThat(memberMapper.findById(99L)).isEmpty();
    }

}
