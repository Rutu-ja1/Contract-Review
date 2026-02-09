package com.rutuja.contract_review.repository;

import com.rutuja.contract_review.model.Contract;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContractRepository extends JpaRepository<Contract, Long> {
}
