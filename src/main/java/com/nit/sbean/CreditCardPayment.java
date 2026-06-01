package com.nit.sbean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("credit")
public class CreditCardPayment implements PaymentService {
	@Value("${payment.credit.base}")
	double base;
	
	@Value("${payment.credit.percentage}")
	double persentage;
	
	public double getBase() {
		return base;
	}

	public void setBase(double base) {
		this.base = base;
	}

	public double getPersentage() {
		return persentage;
	}

	public void setPersentage(double persentage) {
		 System.out.println(base +  "\n " + persentage);
		this.persentage = persentage;
	}


	@Override
	public double calculateFee(double amount) {
		 
		System.out.println(base + "\n" + persentage);
		return ((amount / 100.0)*persentage)+base;
		 
	}

}
