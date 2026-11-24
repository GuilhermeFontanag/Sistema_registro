package com.senai.based.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;
import org.hibernate.validator.constraints.br.CPF;

@Entity
public class User {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;
    @NotBlank
    private String name;
    @Email
    private String email;
    @Size(min = 6,max = 20, message = "tamanho deve ser entre 6 e 20 caracteres")
    private String pass;
    @CPF
    private String cpf;
    @NotNull
    private int age;


    public User() {
    }

    public User(Integer id, String name, String email, String pass, String cpf, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.pass = pass;
        this.cpf = cpf;
        this.age = age;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
