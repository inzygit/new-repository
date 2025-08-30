package com.financialtracker.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.financialtracker.model.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

	List<Payment> findByDate(LocalDate today);
	
	@Query("SELECT COUNT(p) FROM Payment p")
    Long getTotalTranscation();
	
	@Query("SELECT COUNT(p) FROM Payment p WHERE  p.type = 'credit'")
	Long getTotalCredit();

	@Query("SELECT COUNT(p) FROM Payment p WHERE  p.type = 'debit'")
	Long getTotalDebit();


	
	

   

}