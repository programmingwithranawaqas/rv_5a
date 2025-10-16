package com.example.rv_5a;

public class ChatUser {
    String img_url;
    String username;
    String last_msg;
    String time;

    int unread_msgs;

    public ChatUser() {
    }

    public ChatUser(String img_url, String username, String last_msg, String time, int unread_msgs) {
        this.img_url = img_url;
        this.username = username;
        this.last_msg = last_msg;
        this.time = time;
        this.unread_msgs = unread_msgs;
    }

    public int getUnread_msgs() {
        return unread_msgs;
    }

    public void setUnread_msgs(int unread_msgs) {
        this.unread_msgs = unread_msgs;
    }

    public String getImg_url() {
        return img_url;
    }

    public void setImg_url(String img_url) {
        this.img_url = img_url;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getLast_msg() {
        return last_msg;
    }

    public void setLast_msg(String last_msg) {
        this.last_msg = last_msg;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
