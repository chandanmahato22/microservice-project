package in.chandan.order_service.service;

import in.chandan.order_service.Dto.InventoryResponse;
import in.chandan.order_service.Dto.OrderLineItemsDto;
import in.chandan.order_service.Dto.OrdersRequest;
import in.chandan.order_service.model.OrderLineItems;
import in.chandan.order_service.model.Orders;
import in.chandan.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final WebClient.Builder webClientBuilder;

    public void placeOrder(OrdersRequest ordersRequest) {
        Orders orders = new Orders();
        orders.setOrderNumber(UUID.randomUUID().toString());
        List<OrderLineItems> orderLineItems = ordersRequest.getOrderLineItemsList().stream()
                .map(this::maptoDto).toList();

        orders.setOrderLineItemsList(orderLineItems);

        List<String> skuCodes = orders.getOrderLineItemsList().stream()
                .map(OrderLineItems::getSkuCode)
                .toList();


        InventoryResponse[] responses = webClientBuilder.build().get()
                        .uri("http://inventory-service/api/inventory",
                                uriBuider -> uriBuider.queryParam("skuCode", skuCodes).build())
                        .retrieve()
                        .bodyToMono(InventoryResponse[].class)
                        .block();

        boolean allProduct = Arrays.stream(responses).allMatch(InventoryResponse::isInStock);

        if(allProduct) {
            orderRepository.save(orders);
        }else {
            throw new IllegalArgumentException("Product is not in stock, please try again later");
        }
    }

    private OrderLineItems maptoDto(OrderLineItemsDto orderLineItemsDto) {
        OrderLineItems orderItem = new OrderLineItems();
        orderItem.setPrice(orderLineItemsDto.getPrice());
        orderItem.setQuantity(orderLineItemsDto.getQuantity());
        orderItem.setSkuCode(orderLineItemsDto.getSkuCode());
        return orderItem;
    }
}
