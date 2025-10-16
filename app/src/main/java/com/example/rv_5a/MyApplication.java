package com.example.rv_5a;

import android.app.Application;

import java.util.ArrayList;

public class MyApplication extends Application {
    public static ArrayList<ChatUser> users;

    @Override
    public void onCreate() {
        super.onCreate();
        users = new ArrayList<>();
        // String img_url, String username, String last_msg, String time, int unread_msgs
        users.add(new ChatUser("img1", "Hannan Khan", "Tum aye ku nahi?", "11:30 AM", 0));
        users.add(new ChatUser("img2", "Hina Khan", "How are you?", "11:30 AM", 2));
        users.add(new ChatUser("img1", "Rida Khan", "Ok I am coming in a minute, just wait for me in the bus stop.", "11:30 AM", 0));
users.add(new ChatUser("img1", "Hannan Khan", "Tum aye ku nahi?", "11:30 AM", 0));
        users.add(new ChatUser("img2", "Hina Khan", "How are you?", "11:30 AM", 2));
        users.add(new ChatUser("img1", "Rida Khan", "Ok I am coming in a minute, just wait for me in the bus stop.", "11:30 AM", 0));
users.add(new ChatUser("img1", "Hannan Khan", "Tum aye ku nahi?", "11:30 AM", 0));
        users.add(new ChatUser("img2", "Hina Khan", "How are you?", "11:30 AM", 2));
        users.add(new ChatUser("img1", "Rida Khan", "Ok I am coming in a minute, just wait for me in the bus stop.", "11:30 AM", 0));
users.add(new ChatUser("img1", "Hannan Khan", "Tum aye ku nahi?", "11:30 AM", 0));
        users.add(new ChatUser("img2", "Hina Khan", "How are you?", "11:30 AM", 2));
        users.add(new ChatUser("img1", "Rida Khan", "Ok I am coming in a minute, just wait for me in the bus stop.", "11:30 AM", 0));
users.add(new ChatUser("img1", "Hannan Khan", "Tum aye ku nahi?", "11:30 AM", 0));
        users.add(new ChatUser("img2", "Hina Khan", "How are you?", "11:30 AM", 2));
        users.add(new ChatUser("img1", "Rida Khan", "Ok I am coming in a minute, just wait for me in the bus stop.", "11:30 AM", 0));
users.add(new ChatUser("img1", "Hannan Khan", "Tum aye ku nahi?", "11:30 AM", 0));
        users.add(new ChatUser("img2", "Hina Khan", "How are you?", "11:30 AM", 2));
        users.add(new ChatUser("img1", "Rida Khan", "Ok I am coming in a minute, just wait for me in the bus stop.", "11:30 AM", 0));

    }
}
