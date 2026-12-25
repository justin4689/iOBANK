package com.iobank.IOBANK.dtos;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

@Data
public class UserRequest {

    @NotBlank
    private String firstName ;

    @NotBlank
    private String  lastName ;

    @NotBlank
    private String userName ;

    @NotNull
    private Date dob ;

    private long tel ;

    private String gender ;


    @NotBlank
    private  String password ;

}
