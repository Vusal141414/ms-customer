package ms_costumer.ms_customer.dto.response;


import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import static lombok.AccessLevel.PRIVATE;

@Data
@Builder
@FieldDefaults(level= PRIVATE)
public class CustomerResponse {
    Long id;
    String name;
    String surname;
    String address;
}
