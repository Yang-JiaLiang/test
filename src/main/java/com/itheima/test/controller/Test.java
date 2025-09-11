package com.itheima.test.controller;

import lombok.SneakyThrows;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Test {
    public static void main(String[] args) {
        try {
            FileReader reader = new FileReader("test.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
