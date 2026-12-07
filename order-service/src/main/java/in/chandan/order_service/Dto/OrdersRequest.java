package in.chandan.order_service.Dto;

import in.chandan.order_service.model.OrderLineItems;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrdersRequest {
    private List<OrderLineItemsDto> orderLineItemsList;
}
