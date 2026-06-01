package com.nit.sbean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("debit")
public class DebitCardPayment implements PaymentService {

	@Value("${payment.debit.base}")
	double base;
	
	@Value("${payment.debit.percentage}")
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
		this.persentage = persentage;
	}


	@Override
	public double calculateFee(double amount) {
		System.out.println(base + "\n" + persentage);
		double amt= ((amount / 100.0)*persentage)+base;
		System.out.println(base + "\n" + persentage);
		return amt;
	}

}
