package com.julioo19.clipboard;

import com.julioo19.message.MessageSender;
import com.julioo19.shared.utils.ImageUtils;

import java.awt.image.BufferedImage;

public class ClipboardSync implements ClipboardListener{

    private final MessageSender messageSender;

    public ClipboardSync(MessageSender messageSender) {
        this.messageSender = messageSender;
    }

    @Override
    public void onTextChanged(String text) {
        messageSender.sendText(text);
    }

    @Override
    public void onImageChanged(BufferedImage bimage) {
        messageSender.sendImage(bimage);
    }
}
