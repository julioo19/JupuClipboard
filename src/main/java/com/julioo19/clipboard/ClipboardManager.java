package com.julioo19.clipboard;

import com.julioo19.shared.utils.ImageUtils;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class ClipboardManager {

    private final Clipboard clientClipboard;

    public ClipboardManager () {
        this.clientClipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
    }


    public List<DataFlavor> getDataFlavors() {
        return Arrays.asList(clientClipboard.getAvailableDataFlavors());
    }

    public synchronized void setClipboard(Image imageToClipboard){
        ImageSelection imageSelection = new ImageSelection(imageToClipboard);
        clientClipboard.setContents(imageSelection, null);
    }
    public synchronized void setClipboard(String messageToClipboard){
        HTMLSelection htmlSelection = new HTMLSelection(messageToClipboard, messageToClipboard);
        clientClipboard.setContents(htmlSelection, null);

    }

    public synchronized String getClipboard(){
        String clipboardContent = "";
        try{
            Transferable contents = clientClipboard.getContents(null);
            boolean hasTransferableText = contents != null && contents.isDataFlavorSupported(DataFlavor.stringFlavor);
            if (hasTransferableText){
                clipboardContent = (String) contents.getTransferData(DataFlavor.stringFlavor);
            }
            else{
                System.out.println("No text was found in Clipboard!");
            }
        }
        catch (UnsupportedFlavorException e){
            System.err.println("Clipboard data is not text!");
        }
        catch (IOException e){
            System.err.println("An I/O error occurred when retrieving clipboard data!");
        }

        return clipboardContent;
    }

    public synchronized BufferedImage getImageClipboard(){
        BufferedImage clipboardContent = null;
        try{
            Transferable contents = clientClipboard.getContents(null);
            boolean hasTransferableImage = contents != null && contents.isDataFlavorSupported(DataFlavor.imageFlavor);
            if (hasTransferableImage){
                clipboardContent = ImageUtils.toBufferedImage((Image) contents.getTransferData(DataFlavor.imageFlavor));
            }
            else{
                System.out.println("No image was found in clipboard");
            }
        }
        catch (UnsupportedFlavorException e){
            System.err.println("Unsupported Flavor: " + e.getMessage());
        }
        catch (IOException e){
            System.err.println("An I/O error occurred when retrieving clipboard data: " + e.getMessage());
        }
        return clipboardContent;
    }
}
