package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.service.ShipmentService;

@RestController
@RequestMapping("/shipment")
public class ShipmentController
{
    @Autowired
    private ShipmentService shipmentService;

    
    @PostMapping("/add")
    public Shipment addShipment(@RequestBody Shipment shipment)
    {
        return shipmentService.addShipment(shipment);
    }

    
    @PutMapping("/update")
    public Shipment updateShipment(@RequestBody Shipment shipment)
    {
        return shipmentService.updateShipment(shipment);
    }
}