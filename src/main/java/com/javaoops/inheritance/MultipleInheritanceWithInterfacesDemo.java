package com.javaoops.inheritance;

/*
 * MULTIPLE INHERITANCE IN JAVA
 *
 * Java does not allow a class to extend multiple classes.
 * It does allow a class to implement multiple interfaces.
 * This example shows a class receiving two behavior contracts.
 */
interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playMusic();
}

class SmartPhone implements Camera, MusicPlayer {
    public void takePhoto() {
        System.out.println("Photo captured.");
    }

    public void playMusic() {
        System.out.println("Music is playing.");
    }
}

public class MultipleInheritanceWithInterfacesDemo {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        phone.takePhoto();
        phone.playMusic();
    }
}
