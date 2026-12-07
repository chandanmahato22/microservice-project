package in.chandan.order_service.controller;

import in.chandan.order_service.Dto.OrdersRequest;
import in.chandan.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<String> placeOrder(@RequestBody OrdersRequest ordersRequest){
        orderService.placeOrder(ordersRequest);
        return ResponseEntity.status(200).body("order placed successfully");
    }


}
