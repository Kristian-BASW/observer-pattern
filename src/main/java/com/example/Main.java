package com.example;

public class Main {
    public static void main(String[] args) {
        SubscriberA a = new SubscriberA();
        SubscriberB b = new SubscriberB();

        YouTubeChannel channel = new YouTubeChannel(a, b);
        channel.uploadVideo("Observer Pattern in Java");
    }
}