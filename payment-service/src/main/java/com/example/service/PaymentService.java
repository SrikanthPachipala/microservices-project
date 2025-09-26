package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Payment;
import com.example.repository.PaymentRepository;

@Service
public class PaymentService {
	@Autowired
	private final PaymentRepository repository;

	public PaymentService(PaymentRepository repository) {
		this.repository = repository;
	}

	public Payment savePayment(Payment payment) {
		return repository.save(payment);
	}

	public List<Payment> getAllPayments() {
		return repository.findAll();
	}

	public Optional<Payment> getPaymentById(Long id) {
		return repository.findById(id);
	}

	public Payment updatePayment(Long id, Payment updatedPayment) {
		return repository.findById(id).map(payment -> {
			payment.setPaymentMethod(updatedPayment.getPaymentMethod());
			payment.setAmount(updatedPayment.getAmount());
			payment.setStatus(updatedPayment.getStatus());
			payment.setOrderId(updatedPayment.getOrderId());
			return repository.save(payment);
		}).orElseThrow(() -> new RuntimeException("Payment not found"));
	}

	public void deletePayment(Long id) {
		repository.deleteById(id);
	}

}
