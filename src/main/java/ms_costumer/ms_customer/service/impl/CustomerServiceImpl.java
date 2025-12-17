package ms_costumer.ms_customer.service.impl;

import lombok.RequiredArgsConstructor;
import ms_costumer.ms_customer.dao.entity.Customer;
import ms_costumer.ms_customer.dao.repository.CustomerRepository;
import ms_costumer.ms_customer.dto.request.CustomerRequest;
import ms_costumer.ms_customer.dto.response.CustomerResponse;
import ms_costumer.ms_customer.exception.NotFoundException;
import ms_costumer.ms_customer.mapper.CustomerMapper;
import ms_costumer.ms_customer.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    @Override
    public CustomerResponse create(CustomerRequest request) {
        Customer customer = mapper.toEntity(request);
        repository.save(customer);
        return mapper.toResponse(customer);
    }

    @Override
    public CustomerResponse getById(Long id) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer not found"));
        return mapper.toResponse(customer);
    }

    @Override
    public List<CustomerResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
