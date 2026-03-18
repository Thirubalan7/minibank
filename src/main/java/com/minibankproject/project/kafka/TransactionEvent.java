package com.minibankproject.project.kafka;

import com.minibankproject.project.enums.TransactionType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransactionEvent<T> {

    private Long accountNumber;
    private Double amount;
    @Enumerated(EnumType.STRING)
    private TransactionType type;
}