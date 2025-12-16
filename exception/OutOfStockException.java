package com.klu.exception;


	            

	public class OutOfStockException extends Exception {  
	    public OutOfStockException(String itemName) {     
	        super(itemName + " is out of stock for requested quantity");  
	    }
	}


