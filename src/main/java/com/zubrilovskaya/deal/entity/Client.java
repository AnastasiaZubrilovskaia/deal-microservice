package com.zubrilovskaya.deal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "client")
@Getter
@Setter
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "client_id")
    private UUID clientId;

    private String lastName;
    private String firstName;
    private String middleName;

    private LocalDate birthDate;
    private String email;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "passport_id")
    private Passport passport;
    
}
