package com.example.banking.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @Email(message = "Invalid email")
    private String email;

    @PositiveOrZero(message = "Balance cannot be negative")
    private double balance;

    public String getName(){

        return name;
    }

    public void setName(){

        this.name = name;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(){

        this.email = email;
    }

    public double getBalance() {

        return balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }


}


