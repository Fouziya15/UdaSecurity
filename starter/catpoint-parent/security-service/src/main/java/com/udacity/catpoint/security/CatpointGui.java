package com.udacity.catpoint.security;

import com.udacity.catpoint.image.FakeImageService;

public class CatpointGui {

    public static void main(String[] args) {

        SecurityRepository repository = new PretendDatabaseSecurityRepository();
        SecurityService service = new SecurityService(repository);

        service.setImageService(new FakeImageService());

        System.out.println("Catpoint system running successfully");
    }
}
