package com.paybridge.payments.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

	@GetMapping("/api/payments/validate")
	public String validatePayment() {
		return "Payment validation result";
	}

}
