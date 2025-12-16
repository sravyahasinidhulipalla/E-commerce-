package com.klu.discount;


	                

	public class FestivalPromo implements DiscountPolicy { 
	    @Override public double applyDiscount(double amount) { 
	        return amount * 0.80;                              
	    }
	    @Override public String name() { return "Festival Promo (20%)"; } 
	}


