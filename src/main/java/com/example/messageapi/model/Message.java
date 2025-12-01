package com.example.messageapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "messages")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String text;

    // Конструкторы
    public Message() {}

    public Message(String text) {
        this.text = text;
    }

    // Геттеры
    public Integer getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    // Сеттеры
    public void setId(Integer id) {
        this.id = id;
    }

    public void setText(String text) {
        this.text = text;
    }
}
