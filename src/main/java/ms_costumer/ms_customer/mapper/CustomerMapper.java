package ms_costumer.ms_customer.mapper;


import ms_costumer.ms_customer.dao.entity.Customer;
import ms_costumer.ms_customer.dto.request.CustomerRequest;
import ms_costumer.ms_customer.dto.response.CustomerResponse;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public Customer toEntity(CustomerRequest request) {
        if (request == null) return null;

        return Customer.builder()
                .name(request.getName())
                .surname(request.getSurname())
                .address(request.getAddress())
                .build();
    }

    public CustomerResponse toResponse(Customer customer) {
        if (customer == null) return null;

        return CustomerResponse.builder()
                .id(customer.getId())
                .name(customer.getName())
                .surname(customer.getSurname())
                .address(customer.getAddress())
                .build();
    }
}
