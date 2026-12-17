package com.julioo19.clipboard;

import com.julioo19.shared.utils.CompareUtils;
import com.julioo19.shared.utils.ImageUtils;

import java.awt.Image;
import java.awt.datatransfer.DataFlavor;
import java.awt.image.BufferedImage;
import java.util.List;

public class ClipboardMonitor implements Runnable {
    private volatile boolean running = true;
    private ClipboardManager clipboardManager;
    private String textContent;
    private BufferedImage imageContent;
    private final ClipboardListener clipboardListener;

    public ClipboardMonitor(ClipboardManager clipboardManager, ClipboardListener clipboardListener) {
        this.clipboardManager = clipboardManager;
        this.clipboardListener = clipboardListener;
    }
    //private Image imageContent = null;


    @Override
    public void run() {
        System.out.println("Listening to clipboard...");
        textContent = clipboardManager.getClipboard();
        imageContent = clipboardManager.getImageClipboard();

        while (running) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.err.println("Thread interrupted while waiting for the Clipboard, cancelling operation...");
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
            List<DataFlavor> dataFlavors = clipboardManager.getDataFlavors();
            if (dataFlavors.contains(DataFlavor.stringFlavor)) {
                String currentText = clipboardManager.getClipboard();
                if (!CompareUtils.isSameText(textContent, currentText)) {
                    textContent = currentText;
                    clipboardListener.onTextChanged(textContent);
                    System.out.println("Clipboard was changed!");
                }
                // won´t contain imageFlavor if image is null
            } else if (dataFlavors.contains(DataFlavor.imageFlavor)) {
                BufferedImage currentImage = clipboardManager.getImageClipboard();
                if (!CompareUtils.isSameImage(imageContent, currentImage)) {
                    imageContent = currentImage;
                    clipboardListener.onImageChanged(imageContent);
                    System.out.println("Clipboard was changed!");
                }
            }
        }

    }

    public void killMonitor() {
        running = false;
    }
}
