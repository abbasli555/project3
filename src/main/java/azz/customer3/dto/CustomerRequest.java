package azz.customer3.dto;

import azz.customer3.entity.Account;
import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.List;


@Data
@Builder
public class CustomerRequest {

    private String name;
    private String surname;
    private String pin;


}
