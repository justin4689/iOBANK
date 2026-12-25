package com.iobank.IOBANK.dtos;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class AccountResponse {

    private String id ;
    private String currency ;
    private String symbol ;
    private String accountName ;

    private  String  accountNumber ;
    private  String balance ;
    private String label ;
    private LocalDateTime createdAt ;


}
