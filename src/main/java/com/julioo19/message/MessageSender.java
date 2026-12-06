package com.julioo19.message;

import com.google.gson.Gson;
import com.julioo19.clipboard.ClipboardSnapshot;

import java.io.DataInputStream;
import java.io.DataOutputStream;

public class MessageSender {
    private DataOutputStream dataOutputStream;

    public MessageSender() {
    }


    public void sendSnapshot(ClipboardSnapshot snapshot) {
        /* TODO:
         * 1. json = toJson(snapshot)
         * 2. bytes = toBytes(json, utf-8)
         * 3. out.writeInt(bytes.length)
         * 4. out.write(bytes)
         * 5. out.flush()
         * */
    }




    private byte[] toBytes(Gson json) {
    }
}
