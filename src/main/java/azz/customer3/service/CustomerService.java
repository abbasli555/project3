package azz.customer3.service;

import azz.customer3.repository.CustomerRepository;
import azz.customer3.dto.CustomerRequest;
import azz.customer3.dto.CustomerResponse;
import azz.customer3.entity.Customer;
import azz.customer3.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    public List<CustomerResponse> getAll(){
        return repository.findAll().stream().map(mapper::mapToResponse).toList();
    }

    public CustomerResponse getById(Integer id){
        Customer customer = repository.findById(id).orElseThrow(()->
                new RuntimeException("Customer not found"));
        return mapper.mapToResponse(customer);
    }

    public CustomerResponse create(CustomerRequest request){
        Customer customer = mapper.mapToEntity(request);
        repository.save(customer);
        return mapper.mapToResponse(customer);
    }

    public void delete(Integer id){
        repository.deleteById(id);
    }

    public List<CustomerResponse>
    getCustomersByBalance(Double balance) {

        return repository
                .findCustomersByBalanceGreaterThan(balance)
                .stream()
                .map(mapper::mapToResponse)
                .toList();
    }
}