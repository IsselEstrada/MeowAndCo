package com.example.example;

public class Student {
    private String id;
    private String name;
    private String career;
    private String email;
    private String password;

    public Student(String id, String name, String career, String email, String password) {
        this.id = id;
        this.name = name;
        this.career = career;
        this.email = email;
        this.password = password;
    }

    public String getId(){ return id; }
    public String getName(){ return name; }
    public String getCareer(){ return career; }
    public String getEmail(){ return email; }
    public String getPassword(){ return password; }
}
