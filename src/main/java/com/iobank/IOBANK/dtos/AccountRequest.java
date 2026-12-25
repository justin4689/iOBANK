package com.iobank.IOBANK.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AccountRequest {

    @NotBlank
    private String currency ;

    @NotBlank
    private String symbol ;

    @NotBlank
     private String code ;

    @NotBlank
     private String accountName;

     private String label ;



}
