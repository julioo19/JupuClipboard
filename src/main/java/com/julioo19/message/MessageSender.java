package com.julioo19.message;
import com.julioo19.shared.utils.ImageUtils;
import java.awt.image.BufferedImage;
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

    public void sendText(String text) {
        try {
            byte[] textBytes = ImageUtils.toBytes(text);
            dataOutputStream.writeInt(textBytes.length);
            dataOutputStream.write(textBytes);
            dataOutputStream.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void sendImage(BufferedImage bimage) {
        try {
            byte[] imageBytes = ImageUtils.toBytes(bimage);
            dataOutputStream.writeInt(imageBytes.length);
            dataOutputStream.write(imageBytes);
            dataOutputStream.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void sendFrame(String type, byte[] content) {

    }
}
