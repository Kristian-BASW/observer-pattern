package com.example;

public class Subscriber implements Observer {

    private String _name;

    public Subscriber(String name) {
        _name = name;
    }

    @Override
    public void update(String videoTitle) {
        System.out.println("\nSubscriber got notification by email: " + videoTitle);
    }
}
