package com.enset.display;

public class ProjecteurVGA implements VGA {
    @Override
    public void print(String message) {
        System.out.println("********** PROJECTEUR VGA **********");
        System.out.println(message);
        System.out.println("************************************");
    }
}