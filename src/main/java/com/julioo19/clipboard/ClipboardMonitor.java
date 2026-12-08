package com.julioo19.clipboard;

import com.julioo19.shared.utils.CompareUtils;
import com.julioo19.shared.utils.ImageUtils;

import java.awt.Image;
import java.awt.datatransfer.DataFlavor;
import java.util.List;

public class ClipboardMonitor implements Runnable {
    private volatile boolean running = true;
    private ClipboardManager clipboardManager;
    private String textContent;
    private Image imageContent;

    public ClipboardMonitor(ClipboardManager clipboardManager) {
        this.clipboardManager = clipboardManager;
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
                    /* TODO: Sender must receive the new value
                     * 1. call toBase64
                     * 2. call serialize(value)
                     * */
                    System.out.println("Clipboard was changed!");
                }
                // wont contain imageFlavor if null
            } else if (dataFlavors.contains(DataFlavor.imageFlavor)) {
                Image currentImage = clipboardManager.getImageClipboard();
                if (!CompareUtils.isSameImage(imageContent, currentImage)) {
                    imageContent = currentImage;

                    /* TODO: Sender must receive new value
                     *
                     *
                     * */
                    System.out.println("Clipboard was changed!");
                }
            }
        }

    }

    public Image getImageContent() {
        return imageContent;
    }

    public String getTextContent() {
        return textContent;
    }
}
