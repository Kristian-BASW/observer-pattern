package com.example;

import java.util.ArrayList;
import java.util.List;

public class YouTubeChannel {
    private List<Observer> subscribers = new ArrayList<Observer>();

    public void subscribe(Observer o){
        subscribers.add(o);
    }

    public void unsubscribe(Observer o){
        subscribers.remove(o);
    }   

    public void uploadVideo(String title) {
        for (Observer subscriber : subscribers) {
            subscriber.update(title);
        }
    }
}
