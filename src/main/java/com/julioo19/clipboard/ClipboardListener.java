package com.julioo19.clipboard;

import java.awt.image.BufferedImage;

public interface ClipboardListener {

    void onTextChanged(String text);
    void onImageChanged(BufferedImage bimage);
}
