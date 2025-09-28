/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.paymentchain.sale.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Data;



@Data
@Entity
@Table(name = "sales_detail")
public class SaleDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "unit_price", nullable = false)
    private BigDecimal unitPrice;

    @Column(name = "iva", nullable = false)
    private BigDecimal iva;

    @Column(name = "total_line", nullable = false)
    private BigDecimal totalLine;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sale_id", nullable = false)
    @JsonIgnore 
    private SaleHeader saleHeader;

   
    public void calcularTotalLine() {
    if (unitPrice != null && quantity != null && iva != null) {
        
        BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
        this.totalLine = subtotal.add(this.iva);
        
       
    }
}
}






