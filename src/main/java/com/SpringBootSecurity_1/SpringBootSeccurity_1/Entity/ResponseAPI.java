package com.SpringBootSecurity_1.SpringBootSeccurity_1.Entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ResponseAPI <T>{
    private String message;
    private T data;

}
