package com.app.QuizApp.Dtos;

import java.util.Objects;

public class TestData {

    String name;
    String email;
    int age;

    public TestData(){
        name = "Sainath Ibitwar";
        email = "sainathibitwar27@gmail.com";
        age = 24;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TestData testData = (TestData) o;
        return age == testData.age && Objects.equals(name, testData.name) && Objects.equals(email, testData.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, email, age);
    }

    @Override
    public String toString() {
        return "TestData{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                '}';
    }
}
