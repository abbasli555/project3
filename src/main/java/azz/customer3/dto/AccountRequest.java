package azz.customer3.dto;

import azz.customer3.entity.Customer;
import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Component;


@Data
@Builder
public class AccountRequest {
    private Double Balance;
    private String accountNumber;
    private Integer customerId;
}
