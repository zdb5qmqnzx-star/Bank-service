package ma.formations.graphql.bank_service.service;

import ma.formations.graphql.bank_service.dtos.bankaccount.AddBankAccountRequest;
import ma.formations.graphql.bank_service.dtos.bankaccount.AddBankAccountResponse;
import ma.formations.graphql.bank_service.dtos.bankaccount.BankAccountDto;

import java.util.List;
public interface IBankAccountService {
    AddBankAccountResponse saveBankAccount(AddBankAccountRequest dto);

    List<BankAccountDto> getAllBankAccounts();

    BankAccountDto getBankAccountByRib(String rib);
}