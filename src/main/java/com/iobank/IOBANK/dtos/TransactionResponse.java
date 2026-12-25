package com.iobank.IOBANK.dtos;

import com.iobank.IOBANK.enums.Status;
import com.iobank.IOBANK.enums.Type;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TransactionResponse {

    private String id ;
    private Double amount  ;
    private Double txFee ;

    private String sender  ;

    private String receiver ;
    private Status status ;
    private Type  type ;
    private LocalDateTime createAt ;
}
