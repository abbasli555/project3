package azz.customer3.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AccountResponse {
    private Integer id;
    private String accountNumber;
    private Double balance;

}
