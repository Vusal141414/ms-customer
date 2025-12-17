package ms_costumer.ms_customer.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ms_costumer.ms_customer.dto.request.CustomerRequest;
import ms_costumer.ms_customer.dto.response.CustomerResponse;
import ms_costumer.ms_customer.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService service;

    @PostMapping
    public CustomerResponse create(@RequestBody @Valid CustomerRequest request) {

        return service.create(request);
    }

    @GetMapping("/{id}")
    public CustomerResponse getById(@PathVariable Long id) {

        return service.getById(id);
    }

    @GetMapping
    public List<CustomerResponse> getAll() {

        return service.getAll();
    }
}
