package org.sid.bank_account_service.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.sid.bank_account_service.dto.BankAccountRequestDTO;
import org.sid.bank_account_service.dto.BankAccountResponseDTO;
import org.sid.bank_account_service.entities.AccountType;
import org.sid.bank_account_service.entities.BankAccount;
import org.sid.bank_account_service.mappers.AccountMapper;
import org.sid.bank_account_service.repositories.BankAccountRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AccountServiceImplTest {

    private BankAccountRepository repository;
    private AccountMapper mapper;
    private AccountServiceImpl service;

    @BeforeEach
    void setUp() {
        repository = mock(BankAccountRepository.class);
        mapper = new AccountMapper();
        service = new AccountServiceImpl(repository, mapper);
    }

    private BankAccount createAccount() {
        return BankAccount.builder()
                .id("account-123")
                .createdAt(LocalDate.now())
                .balance(1500.0)
                .currency("MAD")
                .type(AccountType.CURRENT_ACCOUNT)
                .build();
    }

    private BankAccountRequestDTO createRequest() {
        BankAccountRequestDTO dto = new BankAccountRequestDTO();
        dto.setBalance(1500.0);
        dto.setCurrency("MAD");
        dto.setType(AccountType.CURRENT_ACCOUNT);
        return dto;
    }

    @Test
    void addAccountShouldCreateAccount() {
        BankAccountRequestDTO request = createRequest();
        BankAccount savedAccount = createAccount();

        when(repository.save(any(BankAccount.class))).thenReturn(savedAccount);

        BankAccountResponseDTO response = service.addAccount(request);

        assertNotNull(response);
        assertEquals("account-123", response.getId());
        assertEquals(1500.0, response.getBalance());
        assertEquals("MAD", response.getCurrency());

        verify(repository).save(any(BankAccount.class));
    }

    @Test
    void getAccountShouldReturnAccount() {
        BankAccount account = createAccount();

        when(repository.findById("account-123"))
                .thenReturn(Optional.of(account));

        BankAccountResponseDTO response = service.getAccount("account-123");

        assertEquals("account-123", response.getId());
        assertEquals(1500.0, response.getBalance());
        assertEquals(AccountType.CURRENT_ACCOUNT, response.getType());
    }

    @Test
    void updateAccountShouldModifyAccount() {
        BankAccount account = createAccount();

        BankAccountRequestDTO request = createRequest();
        request.setBalance(2500.0);

        when(repository.findById("account-123"))
                .thenReturn(Optional.of(account));
        when(repository.save(any(BankAccount.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        BankAccountResponseDTO response =
                service.updateAccount("account-123", request);

        assertEquals(2500.0, response.getBalance());
        assertEquals("MAD", response.getCurrency());

        verify(repository).save(account);
    }

    @Test
    void listAccountsShouldReturnAllAccounts() {
        when(repository.findAll()).thenReturn(List.of(createAccount()));

        List<BankAccountResponseDTO> accounts = service.listAccounts();

        assertEquals(1, accounts.size());
        assertEquals("account-123", accounts.get(0).getId());
    }

    @Test
    void deleteAccountShouldCallRepository() {
        service.deleteAccount("account-123");

        verify(repository).deleteById("account-123");
    }

    @Test
    void getAccountShouldThrowExceptionWhenNotFound() {
        when(repository.findById("unknown"))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.getAccount("unknown")
        );

        assertEquals("Account unknown not found", exception.getMessage());
    }
}
