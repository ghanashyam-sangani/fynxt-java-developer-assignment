package com.fynxt.trading.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "traders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Trader {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String traderCode;

    @Column(nullable = false)
    private String name;

    @Version
    private Long version;
}