package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component("paymentFactory")
public class PaymentFactory {
	 
	
	public PaymentService getInstance(String type) {
		if(type.equalsIgnoreCase("upi")) {
			
			return new UpiPayment();
		}else if(type.equalsIgnoreCase("credit")) {
			return new CreditCardPayment();
		}
		else if(type.equalsIgnoreCase("debit")) {
			return new DebitCardPayment();
		}
		return null;
	}
}
