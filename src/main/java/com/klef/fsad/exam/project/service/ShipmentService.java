package com.klef.fsad.exam.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.project.model.Shipment;
import com.klef.fsad.exam.project.repository.ShipmentRepository;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository repo;

    public Shipment addShipment(Shipment shipment) {
        return repo.save(shipment);
    }

    public Shipment updateShipment(int id, Shipment shipment) {
        Shipment existing = repo.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(shipment.getName());
            existing.setDate(shipment.getDate());
            existing.setStatus(shipment.getStatus());
            return repo.save(existing);
        }
        return null;
    }
}