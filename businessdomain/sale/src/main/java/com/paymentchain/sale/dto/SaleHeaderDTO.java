/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.paymentchain.sale.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.paymentchain.sale.entities.SaleDetail; 
import lombok.Data;

@Data
public class SaleHeaderDTO {
    private String consecutiveNumber;
    private Long customerId;
    private LocalDate date;
    private BigDecimal totalAmount; 
    private String status;

    
    private List<SaleDetailDTO> saleDetails; 
}
