package in.chandan.inventory_service.controller;

import in.chandan.inventory_service.dto.InventoryResponseDto;
import in.chandan.inventory_service.service.InventoryService;
import jakarta.websocket.server.PathParam;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@Slf4j
public class InventoryController {
    private final InventoryService inventoryService;

    @GetMapping
    public ResponseEntity<List<InventoryResponseDto>> isInStock(@RequestParam List<String> skuCode){
        log.info("Checking inventory for skuCode: {}", skuCode);
        List<InventoryResponseDto> ans = inventoryService.isInStock(skuCode);
        return ResponseEntity.ok(ans);
    }
}
