package in.chandan.order_service.service;

import in.chandan.order_service.Dto.OrderLineItemsDto;
import in.chandan.order_service.Dto.OrdersRequest;
import in.chandan.order_service.model.OrderLineItems;
import in.chandan.order_service.model.Orders;
import in.chandan.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public void placeOrder(OrdersRequest ordersRequest) {
        Orders orders = new Orders();
        orders.setOrderNumber(UUID.randomUUID().toString());
        List<OrderLineItems> orderLineItems = ordersRequest.getOrderLineItemsList().stream()
                .map(this::maptoDto).toList();

        orders.setOrderLineItemsList(orderLineItems);

        orderRepository.save(orders);
    }

    private OrderLineItems maptoDto(OrderLineItemsDto orderLineItemsDto) {
        OrderLineItems orderItem = new OrderLineItems();
        orderItem.setPrice(orderLineItemsDto.getPrice());
        orderItem.setQuantity(orderLineItemsDto.getQuantity());
        orderItem.setSkuCode(orderLineItemsDto.getSkuCode());
        return orderItem;
    }
}
