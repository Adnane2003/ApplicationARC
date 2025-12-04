package com.devbuild.notificationservice.grpc;

import com.devbuild.notificationservice.proto.NotificationServiceGrpc;
import com.devbuild.notificationservice.proto.NotifyRequest;
import com.devbuild.notificationservice.proto.NotifyResponse;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@GrpcService
public class NotificationServiceImpl extends NotificationServiceGrpc.NotificationServiceImplBase {

    private static final Logger log = LoggerFactory.getLogger(NotificationServiceImpl.class);

    @Override
    public void notify(NotifyRequest request,
                       StreamObserver<NotifyResponse> responseObserver) {

        log.info("📩 Notification reçue pour email={} | subject={}",
                request.getEmail(), request.getSubject());

        NotifyResponse response = NotifyResponse.newBuilder()
                .setOk(true)
                .setMessage("Notification envoyée avec succès")
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
