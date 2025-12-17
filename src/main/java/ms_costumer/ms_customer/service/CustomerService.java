package ms_costumer.ms_customer.service;

import ms_costumer.ms_customer.dto.request.CustomerRequest;
import ms_costumer.ms_customer.dto.response.CustomerResponse;

import java.util.List;

public interface CustomerService {
    CustomerResponse create(CustomerRequest request);

    CustomerResponse getById(Long id);

    List<CustomerResponse> getAll();
}
