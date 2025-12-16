package com.klu.discount;


	                 

	public class BlackFridayPromo implements DiscountPolicy { 
	    @Override public double applyDiscount(double amount) { 
	        return amount * 0.50;                              
	    }
	    @Override public String name() { return "Black Friday (50%)"; } 
	}


