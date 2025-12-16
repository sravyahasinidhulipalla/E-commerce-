package com.klu.Payment;


            

	public class CardPayment implements Payment {      
	    @Override public boolean pay(double amount) {  
	        return true;                                
	    }
	    @Override public String name() { return "Card"; } 
	}


