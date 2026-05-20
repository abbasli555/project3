package azz.customer3.dto;

import azz.customer3.entity.Account;
import lombok.Builder;
import lombok.Data;

import java.util.List;


@Data
@Builder
public class CustomerResponse {
    private Integer id;
    private String name;
    private String surname;
    private List<AccountResponse> accounts;
}
