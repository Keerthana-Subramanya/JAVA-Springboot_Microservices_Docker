package com.example.Payment_Service.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Payment_Service.Model.PaymentDetails;

public interface PaymentRepo extends JpaRepository<PaymentDetails, Long>{

}
