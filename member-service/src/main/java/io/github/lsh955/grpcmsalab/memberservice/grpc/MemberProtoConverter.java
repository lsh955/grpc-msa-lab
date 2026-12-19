package io.github.lsh955.grpcmsalab.memberservice.grpc;

import com.google.protobuf.Timestamp;
import io.github.lsh955.grpcmsalab.grpc.member.v1.Member;
import io.github.lsh955.grpcmsalab.grpc.member.v1.MemberStatus;
import io.github.lsh955.grpcmsalab.memberservice.domain.MemberEntity;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

// DB 객체 -> 통신 객체 변환 규칙
public final class MemberProtoConverter {

    private MemberProtoConverter() {
        // 인스턴스 생성 방지
    }

    public static Member toProto(MemberEntity entity) {
        return Member.newBuilder()
                .setMemberId(entity.getMemberId())
                .setName(entity.getName())
                .setEmail(entity.getEmail())
                .setStatus(toStatus(entity.getStatus()))
                .setCreatedAt(toTimestamp(entity.getCreatedAt()))
                .build();
    }

    // DB 문자열 상태 → proto enum
    private static Timestamp toTimestamp(LocalDateTime createdAt) {
        Instant instant = createdAt.toInstant(ZoneOffset.UTC);

        return Timestamp.newBuilder()
                .setSeconds(instant.getEpochSecond())
                .setNanos(instant.getNano())
                .build();
    }

    // LocalDateTime → google.protobuf.Timestamp
    private static MemberStatus toStatus(String status) {
        return switch (status) {
            case "ACTIVE" -> MemberStatus.MEMBER_STATUS_ACTIVE;
            case "INACTIVE" -> MemberStatus.MEMBER_STATUS_INACTIVE;
            default -> MemberStatus.MEMBER_STATUS_UNSPECIFIED;
        };
    }

}
