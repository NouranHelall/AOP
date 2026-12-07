
package org.example;

import org.springframework.stereotype.Component;

@Component
public class InventoryServiceImpl implements InventoryService {

    @Override
    @Cacheable
    public int checkStock(String sku) {
        System.out.println("Checking Stock From Database");
        return 50;
    }

    @Override
    public void reserveStock(String sku, int qty) {
        System.out.println("Reserving Stock");

        if (qty > 100) {
            throw new IllegalStateException("Invalid Quantity");
        }
    }
}
