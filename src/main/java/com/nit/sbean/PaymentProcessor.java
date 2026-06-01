package com.nit.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("payementProcessor")
public class PaymentProcessor {
	@Autowired
	@Qualifier("debit")
	PaymentService py; 
	
	@Autowired
	PaymentFactory factory;

	public double getPaymentFee(String type, double amount) {
		
		System.out.println(factory.getInstance(type).calculateFee(amount));
		return py.calculateFee(amount);
//		if (type.equalsIgnoreCase("upi")) {
//			return factory.getInstance("upi").calculateFee(amount);
//			// return service.calculateFee(amount);
//		} else if (type.equalsIgnoreCase("credit")) {
//			return factory.getInstance("credit").calculateFee(amount);
//		} else if (type.equalsIgnoreCase("debit")) {
//			return factory.getInstance("debit").calculateFee(amount);
//		}

		
	}

}
