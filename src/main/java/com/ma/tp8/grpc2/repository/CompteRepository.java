package com.ma.tp8.grpc2.repository;


import com.ma.tp8.grpc2.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, String> {
}