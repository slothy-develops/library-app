package com.kaustuv.library;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Clean Code", "Robert Martin", 2008, "111");
        Book b2 = new Book("Effective Java", "Joshua Bloch", 2018, "222");
        Book b3 = new Book("Head First Java", "Kathy Sierra", 2005, "333");

        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);
    }
}