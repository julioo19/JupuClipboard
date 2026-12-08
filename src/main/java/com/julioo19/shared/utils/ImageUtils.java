package com.julioo19.shared.utils;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;

public final class ImageUtils {

    private static final int SIZE = 32768;

    private ImageUtils() {}

    public static BufferedImage toBufferedImage(Image image) {
        checkImageNotNull(image);
        int width = image.getWidth(null);
        int height = image.getHeight(null);
        checkImageDimensions(width, height);
        if (image instanceof BufferedImage && ((BufferedImage) image).getType() == BufferedImage.TYPE_INT_ARGB) {
            return (BufferedImage) image;
        }
        else {
            BufferedImage bimage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
            Graphics2D bGr = bimage.createGraphics();
            boolean drawn = bGr.drawImage(image, 0, 0, null);
            if (drawn) System.out.println("Image drawn!");
            bGr.dispose();
            return bimage;
        }
    }
    private static void checkImageNotNull(Image image) {
        if (image == null) {
            throw new IllegalArgumentException("Invalid image!");
        }
    }

    private static void checkImageDimensions(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Invalid image dimensions!");
        }
    }

    private static byte[] toBytes(BufferedImage bimage) throws IOException {
        int estimatedSize = Math.max(SIZE, (bimage.getHeight() * bimage.getWidth()) / 2);
        ByteArrayOutputStream baos = new ByteArrayOutputStream(estimatedSize);
        ImageIO.write(bimage, "png", baos);
        return baos.toByteArray();
    }

    public static String toBase64(BufferedImage bimage) throws IOException {
        byte[] imageBytes = ImageUtils.toBytes(bimage);
        return Base64.getEncoder().encodeToString(imageBytes);
    }

}
