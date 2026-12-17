package com.julioo19.message;

import java.io.DataInputStream;
import java.io.IOException;

public class MessageReceiver implements Runnable{
    private DataInputStream in;
    private boolean running;

    public MessageReceiver(DataInputStream in) {
        this.in = in;
        this.running = true;
    }

    @Override
    public void run() {
        while (running) {
            listenMessage();
        }
    }

    private void listenMessage() {
        try {
            int length = in.readInt();
            byte[] payload = new byte[length];
            in.readFully(payload);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


}
