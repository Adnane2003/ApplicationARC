package com.devbuild.notificationservice.kafka;

import com.devbuild.notificationservice.dto.NotificationDTO;
import com.devbuild.notificationservice.proto.NotificationServiceGrpc;
import com.devbuild.notificationservice.proto.NotifyRequest;
import io.grpc.StatusRuntimeException;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EventConsumer {

    private static final Logger log = LoggerFactory.getLogger(EventConsumer.class);

    @GrpcClient("notification-service")
    private NotificationServiceGrpc.NotificationServiceBlockingStub grpcStub;

    @KafkaListener(topics = "notification-topic", groupId = "notification-group")
    public void consume(NotificationDTO dto) {
        log.info("📥 Message Kafka reçu : {}", dto);

        try {
            NotifyRequest request = NotifyRequest.newBuilder()
                    // adapte ces getters à ton NotificationDTO
                    .setEmail(dto.getEmail())
                    .setSubject(dto.getSubject())
                    .setContent(dto.getMessage())
                    .build();

            grpcStub.notify(request);
            log.info("✅ Appel gRPC notify() effectué avec succès");
        } catch (StatusRuntimeException e) {
            log.error("❌ Erreur lors de l'appel gRPC notify()", e);
        }
    }
}
