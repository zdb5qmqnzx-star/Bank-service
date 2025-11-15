package ma.formations.graphql.bank_service.service;

import lombok.AllArgsConstructor;

import ma.formations.graphql.bank_service.dao.BankAccountRepository;
import ma.formations.graphql.bank_service.dao.CustomerRepository;
import ma.formations.graphql.bank_service.dtos.bankaccount.AddBankAccountRequest;
import ma.formations.graphql.bank_service.dtos.bankaccount.AddBankAccountResponse;
import ma.formations.graphql.bank_service.dtos.bankaccount.BankAccountDto;
import ma.formations.graphql.bank_service.enums.AccountStatus;
import ma.formations.graphql.bank_service.exception.BusinessException;
import ma.formations.graphql.bank_service.model.BankAccount;
import ma.formations.graphql.bank_service.model.Customer;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
@AllArgsConstructor
public class BankAccountServiceImpl implements IBankAccountService {
    private final BankAccountRepository bankAccountRepository;
    private final CustomerRepository customerRepository;
    private ModelMapper modelMapper;
    @Override
    public AddBankAccountResponse saveBankAccount(AddBankAccountRequest dto) {
        BankAccount bankAccount = modelMapper.map(dto, BankAccount.class);
        Customer customerP =
                customerRepository.findByIdentityRef(bankAccount.getCustomer().getIdentityRef()).orElseThrow(
                        () -> new BusinessException(String.format("No customer with the identity: %s exist",
                                dto.getCustomerIdentityRef())));
        bankAccount.setAccountStatus(AccountStatus.OPENED);
        bankAccount.setCustomer(customerP);
        bankAccount.setCreatedAt(new Date());
        AddBankAccountResponse response = modelMapper.map(bankAccountRepository.save(bankAccount),
                AddBankAccountResponse.class);
        response.setMessage(String.format("RIB number [%s] for the customer [%s] has been successfully created",
                dto.getRib(), dto.getCustomerIdentityRef()));
        return response;
    }
    @Override
    public List<BankAccountDto> getAllBankAccounts() {
        return bankAccountRepository.findAll().stream().
                map(bankAccount -> modelMapper.map(bankAccount, BankAccountDto.class)).
                collect(Collectors.toList());
    }
    @Override
    public BankAccountDto getBankAccountByRib(String rib) {
        return modelMapper.map(bankAccountRepository.findByRib(rib).orElseThrow(
                () -> new BusinessException(String.format("No Bank Account with rib [%s] exist", rib))), BankAccountDto.class);
    }
}