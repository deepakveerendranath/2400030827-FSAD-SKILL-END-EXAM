package com.klef.fsad.exam.project.repository;

import com.klef.fsad.exam.project.model.Shipment;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipmentRepository extends JpaRepository<Shipment, Integer> {
}