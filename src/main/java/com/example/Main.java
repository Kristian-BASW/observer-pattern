package com.example;

public class Main {
    public static void main(String[] args) {
        YouTubeChannel channel = new YouTubeChannel();
        channel.subscribe(new Subscriber("John Doe"));
        Subscriber math = new Subscriber("Matheus von Ligtenfeld");
        channel.subscribe(math);
        System.out.println("2 subscribers has been added");
        channel.uploadVideo("Observer Pattern in Java");
    
        channel.unsubscribe(math);
        System.out.println("1 subscriber has been removed");
        channel.uploadVideo("Observer Pattern in Java Part 2");
    }
}