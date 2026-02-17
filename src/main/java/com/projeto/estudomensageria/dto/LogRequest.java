package com.projeto.estudomensageria.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LogRequest {

    private String event;
    private String message;
    private Long orderID;

}
