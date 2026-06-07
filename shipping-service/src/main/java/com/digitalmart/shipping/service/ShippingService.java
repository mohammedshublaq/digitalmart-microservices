/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digitalmart.shipping.service;

import com.digitalmart.shipping.model.Shipment;
import com.digitalmart.shipping.repository.ShipmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
/**
 *
 * @author asd
 */
@Service
@RequiredArgsConstructor
public class ShippingService {

    private final ShipmentRepository shipmentRepository;

    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }

    public Optional<Shipment> getShipmentById(Long id) {
        return shipmentRepository.findById(id);
    }

    public Optional<Shipment> getShipmentByOrderId(Long orderId) {
        return shipmentRepository.findByOrderId(orderId);
    }

    public Optional<Shipment> getShipmentByTrackingNumber(String trackingNumber) {
        return shipmentRepository.findByTrackingNumber(trackingNumber);
    }

    public List<Shipment> getShipmentsByCustomerId(Long customerId) {
        return shipmentRepository.findByCustomerId(customerId);
    }

    public Shipment createShipment(Shipment shipment) {
        shipment.setStatus("PREPARING");
        shipment.setTrackingNumber(UUID.randomUUID().toString().substring(0, 10).toUpperCase());
        shipment.setShippingDate(LocalDateTime.now());
        return shipmentRepository.save(shipment);
    }

    public Shipment updateShipmentStatus(Long id, String status) {
        return shipmentRepository.findById(id).map(shipment -> {
            shipment.setStatus(status);
            if (status.equals("DELIVERED")) {
                shipment.setDeliveryDate(LocalDateTime.now());
            }
            return shipmentRepository.save(shipment);
        }).orElseThrow(() -> new RuntimeException("Shipment not found"));
    }
}
