package com.klu.ecops.cart;

import com.klu.ecops.model.Item;
import com.klu.ecops.model.OrderItem;
import java.util.*;

public class Cart {

    private final String cartId;
    private final List<OrderItem> items = new ArrayList<>();

    public Cart(String cartId) {
        this.cartId = cartId;
    }


    public void addItem(Item item, int qty) throws Exception {
        if (!item.isAvailable(qty))
            throw new Exception("Out of stock: " + item.getName());

        item.reduceStock(qty);

        for (OrderItem oi : items) {
            if (oi.getItem().getId().equals(item.getId())) {
                oi.setQuantity(oi.getQuantity() + qty);
                return;
            }
        }
        items.add(new OrderItem(item, qty));
    }

    
    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    
    public double getSubtotal() {
        return items.stream()
                .mapToDouble(OrderItem::lineTotal)
                .sum();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public String getCartId() {
        return cartId;
    }

    public boolean removeItemById(String itemId) {
        Iterator<OrderItem> it = items.iterator();
        while (it.hasNext()) {
            OrderItem oi = it.next();
            if (oi.getItem().getId().equals(itemId)) {
                oi.getItem().increaseStock(oi.getQuantity()); // restore stock
                it.remove();
                return true;
            }
        }
        return false;
    }

    
    public boolean reduceQuantity(String itemId, int reduceBy) {
        for (OrderItem oi : items) {
            if (oi.getItem().getId().equals(itemId)) {
                int newQty = oi.getQuantity() - reduceBy;
                if (newQty > 0) {
                    oi.setQuantity(newQty);
                    oi.getItem().increaseStock(reduceBy); 
                    return true;
                }
            }
        }
        return false;
    }
    public OrderItem findItemById(String itemId) {
        for (OrderItem oi : items) {
            if (oi.getItem().getId().equals(itemId)) {
                return oi;
            }
        }
        return null;
    }
    
    
}
