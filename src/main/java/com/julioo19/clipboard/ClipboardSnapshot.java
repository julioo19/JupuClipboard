package com.julioo19.clipboard;

import com.google.gson.Gson;

import java.time.Instant;

public class ClipboardSnapshot {
    String base64Value;
    /* Instant currentTime;
    *  size;
    *  TYPE;
    *
    * */

    public ClipboardSnapshot(String base64Value) {
        this.base64Value = base64Value;
    }

    public String serialize(ClipboardSnapshot clipboardSnapshot) {
        Gson gson = new Gson();
        return gson.toJson(clipboardSnapshot);
    }
}
