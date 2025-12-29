package com.udacity.catpoint.image;

import java.awt.image.BufferedImage;

public class FakeImageService implements ImageService {

    @Override
    public boolean imageContainsCat(BufferedImage image) {
        return false;
    }
}
