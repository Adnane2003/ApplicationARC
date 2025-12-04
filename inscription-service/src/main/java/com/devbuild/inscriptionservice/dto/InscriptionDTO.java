package com.devbuild.inscriptionservice.dto;

import com.devbuild.inscriptionservice.enums.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.*;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Slf4j
public class InscriptionDTO {

    private String id;
    private String doctorantId;
    private String doctorantEmail;
    private String doctorantName;
    private String directeurId;
    private String directeurName;

    private InscriptionType type;
    private InscriptionStatus status;
    private AnneeAcademique anneeAcademique;

    // Informations académiques
    private String sujetThese;
    private String laboratoire;
    private String specialite;
    private String coDirecteurId;
    private String coDirecteurName;

    // Documents
    private List<String> documentsIds;

    // Workflow
    private String commentaireDirecteur;
    private String commentaireAdmin;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateCreation;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateModification;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateValidation;

    @Retry(name = "userServiceRetry")
    @CircuitBreaker(
            name= "userServiceCB",
            fallbackMethod = "fallbackGetUser"
    )
    public InscriptionDTO createInscription(CreateInscriptionRequest request) {
        return null;
    }

    public InscriptionDTO fallbackGetUser(CreateInscriptionRequest request, Exception ex){
        log.warn("Circuit Breaker OPEN - Fallback activé | Cause: {}", ex.getMessage());

        return InscriptionDTO.builder()
                .doctorantId("User Service unavailable")
                .doctorantId("User Service unavailable")
                .build();
    }
}