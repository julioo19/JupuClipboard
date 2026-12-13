package com.julioo19.shared.utils;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;

public final class CompareUtils {
    private CompareUtils() {
    }

    public static boolean isSameImage(BufferedImage firstImage, BufferedImage secondImage) {
        if (firstImage == null || secondImage == null) {
            return false;
        }
        //BufferedImage firstBufferedImage = ImageUtils.toBufferedImage(firstImage);
        //BufferedImage secondBufferedImage = ImageUtils.toBufferedImage(secondImage);

        DataBuffer dbFirst = firstImage.getData().getDataBuffer();
        int firstImageSize = dbFirst.getSize();
        DataBuffer dbSecond = secondImage.getData().getDataBuffer();
        int secondImageSize = dbSecond.getSize();

        if (secondImageSize == firstImageSize) {
            for (int i = 0; i < secondImageSize; i++) {
                if (dbSecond.getElem(i) != dbFirst.getElem(i)) {
                    return false;
                }
            }
            return true;
        } else {
            return false;
        }
    }

    public static boolean isSameText(String firstInput, String secondInput) {
        return secondInput.equals(firstInput);
    }
}

