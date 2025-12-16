package com.klu.invoice;

                          

	import com.klu.ecops.cart.Cart;                         
	import com.klu.ecops.model.OrderItem;             
	import com.klu.ecops.service.Calculation;                  

	public class InvoiceBuilder {                         
	    public static String build(Cart cart,            
	                               Calculation.Result res,
	                               String customerLine) {
	        StringBuilder sb = new StringBuilder();       
	        sb.append("Customer: ").append(customerLine).append("\n");  
	        sb.append("Cart ID: ").append(cart.getCartId()).append("\n\n");  
	        sb.append("Items:\n");                        
	        for (OrderItem oi : cart.getItems()) {       
	            sb.append(" - ").append(oi).append("\n");  
	        }
	        sb.append("\n").append(res.summary());       
	        sb.append("=================\n");              
	        return sb.toString();                       
	    }
	}


