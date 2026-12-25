package com.iobank.IOBANK.dtos;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponse {


    private String id ;

    private  String firstName ;

    private String lastName ;

    private String userName ;

    private long tel ;

    private String gender ;

    private String tag ;
    private LocalDateTime createAt ;

}
