package in.chandan.microservices.product_service.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ProductRequest{
    String id;
    String name;
    String description;
    BigDecimal price;

}
