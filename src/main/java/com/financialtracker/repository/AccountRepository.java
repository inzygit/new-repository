package com.financialtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.financialtracker.model.Accounts;

@Repository
public interface AccountRepository extends JpaRepository<Accounts, Long> {
	
	@Query("SELECT COUNT(a) FROM Accounts a")
    Long getTotalAccounts();

    @Query("SELECT COUNT(a) FROM Accounts a WHERE a.status = 'Active'")
    Long getActiveAccounts();

    @Query("SELECT COUNT(a) FROM Accounts a WHERE a.status = 'Deactive'")
    Long getDeactiveAccounts();

}
