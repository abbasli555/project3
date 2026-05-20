package azz.customer3.mapper;

import azz.customer3.dto.AccountResponse;
import azz.customer3.dto.CustomerRequest;
import azz.customer3.dto.CustomerResponse;
import azz.customer3.entity.Customer;
import lombok.Builder;
import org.springframework.stereotype.Component;


@Component
@Builder
public class CustomerMapper {
    public  Customer mapToEntity(CustomerRequest request){
        return Customer.builder().
                name(request.getName()).
                pin(request.getPin()).
                surname(request.getSurname()).
                build();
    }

    public CustomerResponse mapToResponse(Customer customer) {

        return CustomerResponse.builder()
                .id(customer.getId())
                .name(customer.getName())
                .surname(customer.getSurname())

                .accounts(
                        customer.getAccounts()
                                .stream()
                                .map(account ->
                                        AccountResponse.builder()
                                                .id(account.getId())
                                                .balance(account.getBalance())
                                                .accountNumber(account.getAccountNumber())
                                                .build()
                                )
                                .toList()
                )
                .build();
    }
}
