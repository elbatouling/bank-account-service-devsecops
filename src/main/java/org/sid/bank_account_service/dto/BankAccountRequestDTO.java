package org.sid.bank_account_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import org.sid.bank_account_service.entities.AccountType;

@Data
public class BankAccountRequestDTO {

    @NotNull(message = "Le solde est obligatoire")
    @PositiveOrZero(message = "Le solde doit être positif ou égal à zéro")
    private Double balance;

    @NotBlank(message = "La devise est obligatoire")
    @Pattern(regexp = "^[A-Z]{3}$", message = "La devise doit contenir 3 lettres majuscules, par exemple MAD")
    private String currency;

    @NotNull(message = "Le type de compte est obligatoire")
    private AccountType type;
}