package com.sb.Assurance.dto;

public record MessageResponse(
    boolean success,
    String message,
    String detail
) {}
