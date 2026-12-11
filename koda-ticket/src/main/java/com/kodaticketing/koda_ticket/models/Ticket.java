package com.kodaticketing.koda_ticket.models;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

// import java.math.BigDecimal;

// import jakarta.validation.constraints.DecimalMin;
// import jakarta.validation.constraints.NotBlank;
// import jakarta.validation.constraints.NotNull;
// import jakarta.validation.constraints.Positive;



// public record Ticket(
//     @Positive(message = "ProductId must be Positive value")
//     long id,

//     @NotBlank(message = "EvenName is Required")
//     String evenName,

//     @NotNull(message = "Price is Required")
//     @DecimalMin(value = "10000.00", inclusive = false, message = "Price minumum 10rb")
//     // @Column(nullable = false)
//     BigDecimal price,

//     @NotNull(message = "availablestock is Required")
//     int availableStock
// ){}

@Entity
@Getter
@Data
@Table(name = "tickets")
// constructor kosong
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @NotBlank(message = "Even Name is required")
    @Size(max = 120)
    @Column(name = "even_name", nullable = false, length = 120)
    private String evenName;

    @NotNull
    @DecimalMin("0.1")
    @Digits(integer = 12, fraction = 2)
    @Column(name = "price", nullable = false, precision = 14, scale = 2)
    private BigDecimal price;

    @PositiveOrZero
    @Max(1_000_000)
    @Column(name = "available_stock", nullable = false)
    private int availableStock;

    public Ticket(String evenName, BigDecimal price, int availableStock) {
        updateDetail(evenName, price, availableStock);
    }

    public void updateDetail(String evenName, BigDecimal price, int availableStock){
        this.evenName = evenName;
        this.price = price;
        this.availableStock =availableStock;
    }
}
