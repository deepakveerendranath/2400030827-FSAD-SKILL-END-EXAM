package com.klef.fsad.exam.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.project.model.Shipment;
import com.klef.fsad.exam.project.service.ShipmentService;

@RestController
@RequestMapping("/shipment")
public class ShipmentController {

    @Autowired
    private ShipmentService service;

    // POST - Add Shipment
    @PostMapping("/add")
    public Shipment addShipment(@RequestBody Shipment shipment) {
        return service.addShipment(shipment);
    }

    // PUT - Update Shipment
    @PutMapping("/update/{id}")
    public Shipment updateShipment(@PathVariable int id, @RequestBody Shipment shipment) {
        return service.updateShipment(id, shipment);
    }
}