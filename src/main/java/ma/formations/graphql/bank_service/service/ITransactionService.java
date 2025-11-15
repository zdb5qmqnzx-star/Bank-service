package ma.formations.graphql.bank_service.service;

import ma.formations.graphql.bank_service.dtos.transaction.AddWirerTransferRequest;
import ma.formations.graphql.bank_service.dtos.transaction.AddWirerTransferResponse;
import ma.formations.graphql.bank_service.dtos.transaction.GetTransactionListRequest;
import ma.formations.graphql.bank_service.dtos.transaction.TransactionDto;

import java.util.Date;
import java.util.List;
public interface ITransactionService {
    AddWirerTransferResponse wiredTransfer(AddWirerTransferRequest dto);
    List<TransactionDto> getTransactions(GetTransactionListRequest dto);
}