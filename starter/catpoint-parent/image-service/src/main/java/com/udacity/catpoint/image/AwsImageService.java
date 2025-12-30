package com.udacity.catpoint.image;

import java.awt.image.BufferedImage;

/**
 * Stub AWS Image Service.
 * This implementation is intentionally simple and does NOT require AWS SDK.
 * Udacity project does not require real AWS integration.
 */
public class AwsImageService implements ImageService {

    @Override
    public boolean imageContainsCat(BufferedImage image, float confidenceThreshhold) {
        // Stub implementation – always returns false
        return false;
    }
}
