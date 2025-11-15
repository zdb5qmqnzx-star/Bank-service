package ma.formations.graphql.bank_service.dtos.customer;


import lombok.Data;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class UpdateCustomerResponse {
    private String message;
    private String identityRef;
    private String username;
    private String firstname;
    private String lastname;
}