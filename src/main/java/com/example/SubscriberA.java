package com.example;

public class SubscriberA {
    public void notifyNewVideo(String title) {
        System.out.println("\nSubscriberA got notification: " + title);
    }
}
