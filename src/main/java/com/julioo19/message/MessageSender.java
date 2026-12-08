package com.julioo19.message;

import com.google.gson.Gson;
import com.julioo19.clipboard.ClipboardSnapshot;

import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class MessageSender {
    private DataOutputStream dataOutputStream;

    public MessageSender(DataOutputStream dataOutputStream) {
        this.dataOutputStream = dataOutputStream;
    }

    public void sendBytes(byte[] bytes) {
        try {
            dataOutputStream.writeInt(bytes.length);
            dataOutputStream.write(bytes);
            dataOutputStream.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
