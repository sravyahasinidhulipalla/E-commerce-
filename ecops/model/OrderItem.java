package com.klu.ecops.model;

public class OrderItem {
	          
	    private Item item;                   
	    private int quantity;                 

	    public OrderItem(Item item, int quantity) { 
	        this.item = item;                 
	        this.quantity = quantity;          
	    }

	    public Item getItem() { return item; } 
	    public int getQuantity() { return quantity; } 
	    public void setQuantity(int q) { this.quantity = q; }

	    public double lineTotal() {            
	        return item.getPrice() * quantity; 
	    }

	    @Override
	    public String toString() {         
	        return item.getName() + " x " + quantity + " = " + String.format("%.2f", lineTotal());
	    }
	}


