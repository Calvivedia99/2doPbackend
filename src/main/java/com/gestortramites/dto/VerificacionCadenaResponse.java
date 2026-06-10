package com.gestortramites.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VerificacionCadenaResponse {

    private boolean integra;
    private String primerEslabonRotoId;
}
