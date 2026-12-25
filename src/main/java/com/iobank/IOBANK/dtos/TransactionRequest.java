package com.iobank.IOBANK.dtos;

import com.iobank.IOBANK.enums.Type;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TransactionRequest {

    @NotNull
    private Double amount ;

    @NotBlank
    private String receiver  ;

     @NotNull
     private Type  type ;

     @NotBlank
     private String accountId ;

}
