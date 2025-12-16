package com.klu.exception;
public class InvalidCouponException extends Exception {   
	    public InvalidCouponException(String code) {          
	        super("Invalid coupon: " + code);                 
	    }
	}

