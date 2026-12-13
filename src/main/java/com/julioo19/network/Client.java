package com.julioo19.network;

import com.julioo19.clipboard.ClipboardManager;
import com.julioo19.clipboard.ClipboardMonitor;
import com.julioo19.clipboard.ClipboardSync;
import com.julioo19.message.MessageSender;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

public class Client {

    private Socket clientSocket;
    private String username;
    private static final int CONNECT_TIMEOUT_MS = 5000;

    public Client(String username) {
        this.username = username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void connectToServer(String host, int port) throws IOException {
        Socket socket = new Socket();
        try {
            socket.connect(new InetSocketAddress(host, port), CONNECT_TIMEOUT_MS);
        } catch (IOException  | IllegalArgumentException e) {
            clientSocket.close();
            throw new RuntimeException(e);
        }
        this.clientSocket = socket;
    }

    public void start() {
        DataOutputStream out = new DataOutputStream(new BufferedOutputStream(clientSocket.getOutputStream()));
        MessageSender messageSender = new MessageSender(out);
        ClipboardManager clipboardManager = new ClipboardManager();
        ClipboardSync clipboardSync = new ClipboardSync(messageSender);
        ClipboardMonitor clipboardMonitor = new ClipboardMonitor(clipboardManager, clipboardSync);
        Thread monitorThread = new Thread();
        monitorThread.start();

    }

}
