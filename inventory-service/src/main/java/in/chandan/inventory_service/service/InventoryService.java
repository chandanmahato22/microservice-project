package in.chandan.inventory_service.service;

import in.chandan.inventory_service.dto.InventoryResponseDto;
import in.chandan.inventory_service.model.Inventory;
import in.chandan.inventory_service.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final InventoryRepository inventoryRepository;

//    public List<InventoryResponseDto> isInStock(List<String> skuCode){
//        return inventoryRepository.findBySkuCodeIn(skuCode).stream()
//                .map(inventory -> InventoryResponseDto.builder().
//                        skuCode(inventory.getSkuCode())
//                        .isInStock(inventory.getQuantity() > 0)
//                        .build()).toList();
//    }

    public boolean isInStock(String skuCode){
        return inventoryRepository.findBySkuCode(skuCode).isPresent() && inventoryRepository.findBySkuCode(skuCode)
                .get().getQuantity() > 0;
    }
}
