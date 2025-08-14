package com.aprendendo.Trello.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class RotaEntity {

    private static long nextId = 1L;


    @Setter(AccessLevel.PRIVATE) private Long id;
    private String descripcao;
    private String areaAbrangencia;
    private BigDecimal pcEficiencia;

    private static Long getNextId(){
        return nextId++;
    }

}
