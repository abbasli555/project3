package azz.customer3.controller;

import azz.customer3.dto.CustomerRequest;
import azz.customer3.dto.CustomerResponse;
import azz.customer3.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService service;

    @GetMapping
    public List<CustomerResponse> getAll(){
        return service.getAll();
    }

    @GetMapping("/id")
    public CustomerResponse getById(Integer id){
        return service.getById(id);
    }

    @PostMapping("/id")
    public CustomerResponse create(CustomerRequest request){
        return service.create(request);
    }

    @DeleteMapping("/id")
    public void delete(Integer id){
        service.delete(id);
    }

    @GetMapping("/balance")
    public List<CustomerResponse> getCustomersByBalance(
            @RequestParam Double amount) {

        return service.getCustomersByBalance(amount);
    }
}

