package com.neurocom.cardapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="cards")

public class Card {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "cardholder_name", nullable = false)
    private String cardHolderName;

    @Column(name = "encrypted_pan", nullable = false, length = 512)
    private String encryptedPan;

    @Column(name = "last4", nullable = false, length = 4)
    private String last4;

    @Column(name = "created_time", nullable = false)
    private LocalDateTime createdTime;

    public Card(){}

    public Card(String cardHolderName, String encryptedPan, String last4, LocalDateTime createdTime){
        this.cardHolderName = cardHolderName;
        this.encryptedPan = encryptedPan;
        this.last4 = last4;
        this.createdTime = createdTime;
    }

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getCardHolderName(){
        return cardHolderName;
    }

    public void setCardHolderName(String cardHolderName){
        this.cardHolderName = cardHolderName;
    }

    public String getEncryptedPan(){
        return encryptedPan;
    }

    public void setEncryptedPan(String encryptedPan){
        this.encryptedPan = encryptedPan;
    }

    public String getLast4(){
        return last4;
    }

    public void setLast4(String last4){
        this.last4 = last4;
    }

    public LocalDateTime getCreatedTime(){
        return createdTime;
    }

    public void setCreatedTime(LocalDateTime createdTime){
        this.createdTime = createdTime;
    }




}
