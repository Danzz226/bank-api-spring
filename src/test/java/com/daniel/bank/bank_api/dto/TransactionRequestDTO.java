package com.daniel.bank.bank_api.dto;

public class TransactionRequestDTO {

    private String description;
    private Double amount;

    // Construtor vazio (obrigatório para frameworks)
    public TransactionRequestDTO() {
    }

    // Construtor completo
    public TransactionRequestDTO(String description, Double amount) {
        this.description = description;
        this.amount = amount;
    }

    // Getters e Setters
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
