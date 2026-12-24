package org.example;

import org.example.service.NameService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        NameService service = new NameService();
        System.out.println(service.getName(0));
    }
}