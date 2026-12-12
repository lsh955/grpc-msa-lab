package io.github.lsh955.grpcmsalab.memberservice.grpc;

import io.github.lsh955.grpcmsalab.grpc.member.v1.*;
import io.grpc.stub.StreamObserver;
import org.springframework.stereotype.Service;

import com.google.protobuf.Timestamp;
import java.time.Instant;

@Service
public class MemberGrpcService extends MemberServiceGrpc.MemberServiceImplBase {

    // 회원 단건 조회
    @Override
    public void getMember(GetMemberRequest request, StreamObserver<GetMemberResponse> responseObserver) {
        // proto 의 member_id 필드 -> 자바에서는 getMemberId() 으로 자동 생성
        long memberId = request.getMemberId();

        // 현재 시각을 Protobuf Timestamp로 변환
        Instant now = Instant.now();
        Timestamp createdAt = Timestamp.newBuilder()
                .setSeconds(now.getEpochSecond())
                .setNanos(now.getNano())
                .build();

        // 응답에 담을 회원 정보
        // Protobuf 메시지는 불변 객체라 생성자 대신 Builder로 만든다
        Member member = Member.newBuilder()
                .setMemberId(memberId)
                .setName("테스트회원")
                .setEmail("test@test.com")
                .setStatus(MemberStatus.MEMBER_STATUS_ACTIVE) // proto enum → Java enum
                .setCreatedAt(createdAt)
                .build();

        // 응답 메시지
        GetMemberResponse response = GetMemberResponse.newBuilder()
                .setMember(member)
                .build();

        // 응답 전송
        responseObserver.onNext(response);
        // 종료
        responseObserver.onCompleted();
    }
}
