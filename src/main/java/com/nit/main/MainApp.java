package com.nit.main;

import java.util.Locale;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbean.PaymentFactory;
import com.nit.sbean.PaymentProcessor;

public class MainApp {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		 System.out.println("Enter the Code of Class : ");
		 String code = sc.next();
		 System.out.println("Enter the amount To be Payed : ");
		 double amount = sc.nextDouble(); 
		 
		 PaymentProcessor pp = ctx.getBean("payementProcessor", PaymentProcessor.class);
		 System.out.println(pp.getPaymentFee(code, amount));
		 
		 
 
		
	}

}
