package com.gestortramites.dto;

import lombok.Data;

@Data
public class InvitarColaboradorRequest {
    private String usuarioInvitadoId;
    private String permisos;
}
