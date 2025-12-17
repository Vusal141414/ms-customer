package ms_costumer.ms_customer.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import static lombok.AccessLevel.PRIVATE;

@Data
@Builder
@FieldDefaults(level= PRIVATE)
public class CustomerRequest {
    @NotBlank(message = "Ad boş ola bilməz")
    @Size(min = 3, max = 50, message = "Ad 3–50 simvol arası olmalıdır")
    String name;
    @NotBlank(message = "Soyad boş ola bilməz")
    @Size(min = 3, max = 50, message = "Soyad 3–50 simvol arası olmalıdır")
    String surname;
    @NotBlank(message = "Adres boş ola bilməz")
    @Size(min = 5, max = 255, message = "Adres 5–255 simvol arası olmalıdır")
    String address;
}
