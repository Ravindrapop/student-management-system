package com.student.management.dto;

public record StudentResponse(
    Long id,
    String name,
    String email,
    String course,
    Integer age
) {}