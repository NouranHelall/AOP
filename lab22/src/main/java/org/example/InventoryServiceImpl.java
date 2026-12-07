package org.example;

public class InventoryServiceImpl implements InventoryService {

    @Override
    public int checkStock(String sku) {
        System.out.println("Checking done");
        return 50;
    }

    @Override
    public void reserveStock(String sku, int qty) {
        if (qty > 100) {
            throw new IllegalStateException("IllegalStateException");
        } else {
            System.out.println("reserveStock done");
        }
    }
}
