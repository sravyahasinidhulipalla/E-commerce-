package com.klu.Payment;


                    

	public class PaymentFactory {               
	    public static Payment getPayment(String type) { 
	        if (type == null) return null;      
	        switch (type.toLowerCase()) {      
	            case "upi":  return new UpiPayment();   
	            case "cash": return new CashPayment();  
	            case "card": return new CardPayment();  
	            default:     return null;               
	        }
	    }
	}


