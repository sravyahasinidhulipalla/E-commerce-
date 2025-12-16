package com.klu.ecops.model;

public class Item {
	
	    private String id;                     
	    private String name;               
	    private double price;             
	    private int stock;                   

	    public Item(String id, String name, double price, int stock) { 
	        this.id = id;                      
	        this.name = name;               
	        this.price = price;               
	        this.stock = stock;          
	    }

	    public String getId() { return id; } 
	    public String getName() { return name; } 
	    public double getPrice() { return price; } 
	    public int getStock() { return stock; }

	    public boolean isAvailable(int qty) {  
	        return stock >= qty;               
	    }

	    public void reduceStock(int qty) {     
	        this.stock -= qty;                
	    }

	    @Override
	    public String toString() {              
	        return id + " - " + name + " : " + price + " (stock: " + stock + ")";
	    }
	    public void increaseStock(int qty) {
	        this.stock += qty;
	    }

	}


