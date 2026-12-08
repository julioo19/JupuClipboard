package com.julioo19.network;

import com.julioo19.clipboard.ClipboardManager;
import com.julioo19.clipboard.ClipboardMonitor;

import java.net.Socket;

public class Client {

    private Socket clientSocket;
    private String username;
    //private String host;
    //private int port;
    private static final int CONNECT_TIMEOUT_MS = 5000;
    private final ClipboardMonitor clipboardMonitor;

    public Client(String username) {
        this.clipboardMonitor = new ClipboardMonitor(new ClipboardManager());
        this.username = username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

}
