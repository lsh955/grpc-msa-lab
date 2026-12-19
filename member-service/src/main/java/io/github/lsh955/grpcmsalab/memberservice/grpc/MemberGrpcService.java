package io.github.lsh955.grpcmsalab.memberservice.grpc;

import io.github.lsh955.grpcmsalab.grpc.member.v1.*;
import io.github.lsh955.grpcmsalab.memberservice.domain.MemberEntity;
import io.github.lsh955.grpcmsalab.memberservice.service.MemberQueryService;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

// gRPC 진입점
// - 요청 검증 → 업무 로직 호출 → proto 변환 → gRPC 상태 코드로 응답
@Service
@RequiredArgsConstructor
public class MemberGrpcService extends MemberServiceGrpc.MemberServiceImplBase {

    private final MemberQueryService memberQueryService;

    @Override
    public void getMember(GetMemberRequest request, StreamObserver<GetMemberResponse> responseObserver) {
        long memberId = request.getMemberId();

        // 값을 안 보내면 0 이 들어오므로, 0 이하를 잘못된 요청으로 처리
        if(memberId <= 0) {
            responseObserver.onError(Status.INVALID_ARGUMENT
                    .withDescription("memberId는 1 이상이어야 합니다. memberId = " + memberId)
                    .asRuntimeException());

            return;
        }

        Optional<MemberEntity> found = memberQueryService.findMember(memberId);

        // 조회 결과 없을 시,
        if(found.isEmpty()) {
            responseObserver.onError(Status.NOT_FOUND
                    .withDescription("회원을 찾을 수 없습니다. memberId = " + memberId)
                    .asRuntimeException());

            return;
        }

        GetMemberResponse response = GetMemberResponse.newBuilder()
                .setMember(MemberProtoConverter.toProto(found.get()))
                .build();

        responseObserver.onNext(response); // 응답 전송
        responseObserver.onCompleted();    // 종료
    }

}
