package com.klu.discount;


                 
public class NoDiscount implements DiscountPolicy {  
	    @Override public double applyDiscount(double amount) {  
	        return amount;                                     
	    }
	    @Override public String name() { return "No Discount"; }  
	}


