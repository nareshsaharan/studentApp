package com.acciojob.studentapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class StudentCreateDTO {

    @NotBlank
    private String name;
    @Min(0) @Max(120)
    private Integer age;
    @Email
    private String email;


    public void setName(String name) {
        this.name = name;
    }

    public StudentCreateDTO() {}

    public StudentCreateDTO(String name, Integer age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }



}
