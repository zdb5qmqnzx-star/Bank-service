package ma.formations.graphql.bank_service.dtos.customer;


import lombok.Data;

@Data
public class UpdateCustomerRequest {
    private Long id;
    private String firstname;
    private String lastname;
    private String username;
}
