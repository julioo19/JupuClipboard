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
    private ClipboardMonitor clipboardMonitor;

    public Client(String username) {
        this.username = username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void connectToServer(String host, int port)  {
        Socket socket = new Socket();
        try {
            socket.connect(new InetSocketAddress(host, port), CONNECT_TIMEOUT_MS);
        } catch (IOException  | IllegalArgumentException e) {
            disconnect();
            throw new RuntimeException(e);
        }
        this.clientSocket = socket;
    }

    public void start() {
        try {
            DataOutputStream out = new DataOutputStream(new BufferedOutputStream(clientSocket.getOutputStream()));
            MessageSender messageSender = new MessageSender(out);
            ClipboardManager clipboardManager = new ClipboardManager();
            ClipboardSync clipboardSync = new ClipboardSync(messageSender);
            clipboardMonitor = new ClipboardMonitor(clipboardManager, clipboardSync);
            Thread monitorThread = new Thread(clipboardMonitor);
            monitorThread.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void disconnect() {
        try {
            if (clientSocket != null && clientSocket.isConnected()) {
                clientSocket.close();
                clipboardMonitor.killMonitor();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
