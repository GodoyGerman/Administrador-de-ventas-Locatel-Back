/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.paymentchain.sale.controller;

import com.paymentchain.sale.dto.SaleHeaderDTO;
import com.paymentchain.sale.entities.SaleDetail;
import com.paymentchain.sale.entities.SaleHeader;
import com.paymentchain.sale.repository.SaleHeaderRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/sales")
public class SaleController {

    private final SaleHeaderRepository repository;

    public SaleController(SaleHeaderRepository repository) {
        this.repository = repository;
    }

    // POST: Crear una nueva venta
    @PostMapping
    public ResponseEntity<SaleHeader> createSale(@RequestBody SaleHeaderDTO dto) {
        SaleHeader sale = new SaleHeader();
        sale.setConsecutiveNumber(dto.getConsecutiveNumber());
        sale.setCustomerId(dto.getCustomerId());
        sale.setDate(dto.getDate());
        sale.setStatus(dto.getStatus() != null ? dto.getStatus() : "PENDIENTE");

        if (dto.getSaleDetails() != null && !dto.getSaleDetails().isEmpty()) {
            
            // Paso 1: Mapear DTO a Entidad y calcular el totalLine de cada detalle
            List<SaleDetail> details = dto.getSaleDetails().stream().map(d -> {
                SaleDetail detail = new SaleDetail();
                detail.setProductId(d.getProductId());
                detail.setQuantity(d.getQuantity());
                detail.setUnitPrice(d.getUnitPrice());
                detail.setIva(d.getIva()); // Monto de IVA
                
                // Cálculo del totalLine: (Precio * Cantidad) + IVA
                BigDecimal subtotal = d.getUnitPrice().multiply(BigDecimal.valueOf(d.getQuantity()));
                BigDecimal totalLine = subtotal.add(d.getIva());
                detail.setTotalLine(totalLine);
                
                // Relación con el encabezado
                detail.setSaleHeader(sale);
                return detail;
            }).toList();

            // Paso 2: Calcular el total general (TotalAmount) usando la lista de detalles
            BigDecimal totalGeneral = details.stream()
                .map(SaleDetail::getTotalLine)
                .reduce(BigDecimal.ZERO, BigDecimal::add); // Acumula todos los totalLine

            sale.setTotalAmount(totalGeneral); // Establece el monto calculado
            sale.setSaleDetails(details);
            
        } else {
            // Si no hay detalles
            sale.setTotalAmount(BigDecimal.ZERO);
        }

        SaleHeader savedSale = repository.save(sale);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedSale);
    }


    // GET: Listar todas las ventas
    @GetMapping
    public ResponseEntity<?> getAllSales() {
        return ResponseEntity.ok(repository.findAll());
    }

    // GET: Obtener venta por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getSaleById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}


   



