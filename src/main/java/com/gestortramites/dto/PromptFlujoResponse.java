package com.gestortramites.dto;

import com.gestortramites.models.DiagramaWorkflow;
import com.gestortramites.models.FlujoTransicion;
import com.gestortramites.models.NodoDiagrama;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class PromptFlujoResponse {
    private DiagramaWorkflow diagrama;
    private List<NodoDiagrama> nodos;
    private List<FlujoTransicion> transiciones;
    private String promptUsado;
}
