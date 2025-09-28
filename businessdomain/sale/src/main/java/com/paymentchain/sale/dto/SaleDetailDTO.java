/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.paymentchain.sale.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class SaleDetailDTO {
   
    private Long productId; 
    private Integer quantity;
    private BigDecimal unitPrice;
    
    
    private BigDecimal iva; 
    
    
}