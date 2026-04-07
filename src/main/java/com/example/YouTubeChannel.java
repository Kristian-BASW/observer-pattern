package com.example;

public class YouTubeChannel {
    private SubscriberA subA;
    private SubscriberB subB;

    public YouTubeChannel(SubscriberA subA, SubscriberB subB) {
        this.subA = subA;
        this.subB = subB;
    }

    public void uploadVideo(String title) {
        System.out.println("\nNew video uploaded: " + title + "\n");

        // Direct dependencies
        subA.notifyNewVideo(title);
        subB.notifyNewVideo(title);
    }
}
