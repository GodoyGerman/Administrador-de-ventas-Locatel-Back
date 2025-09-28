/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Germancho
 */

package com.paymentchain.sale.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "sales_header")
public class SaleHeader {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "consecutive_number", nullable = false, unique = true)
    private String consecutiveNumber;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "total_amount", nullable = false)
    private BigDecimal totalAmount;

    @Column(name = "status", columnDefinition = "varchar(255) default 'PENDIENTE'")
    private String status = "PENDIENTE";

    @OneToMany(mappedBy = "saleHeader", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SaleDetail> saleDetails = new ArrayList<>();

    public void setSaleDetails(List<SaleDetail> saleDetails) {
        this.saleDetails.clear();
        if (saleDetails != null) {
            saleDetails.forEach(detail -> detail.setSaleHeader(this));
            this.saleDetails.addAll(saleDetails);
        }
    }
}

