package com.example;

public class SubscriberB {
    public void notifyNewVideo(String title) {
        System.out.println("\nSubscriberB got notification: " + title);
    }
}
