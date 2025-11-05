package com.nextdev.email;

import com.nextdev.email.Enums.EmailStatus;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;
import java.util.UUID;

public record EmailDTO(
        UUID id,
        String emaiLSubject,
        String body


) {
}
