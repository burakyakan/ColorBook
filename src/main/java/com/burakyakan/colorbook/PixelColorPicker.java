/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.burakyakan.colorbook;

import java.awt.Robot;
import java.awt.Color;
import java.awt.Point;
import java.awt.MouseInfo;

/**
 *
 * @author burak
 */
public class PixelColorPicker {

    
    public void PickColor() {
        try {
            System.out.println("Renk seçme başladı.\n");
            System.out.println("Lütfen cursoru pixele yerleştirin\n");
            System.out.println("3sn sonra başlayacak\n");

            Thread.sleep(3000);

            Point mouseLocation = MouseInfo.getPointerInfo().getLocation();
            int x = mouseLocation.x;
            int y = mouseLocation.y;
            System.out.println("Selected Location: " + x + " , " + y);

            Robot robot = new Robot();

            Color pixelColor = robot.getPixelColor(x, y);

            int red = pixelColor.getRed();
            int green = pixelColor.getGreen();
            int blue = pixelColor.getBlue();
            System.out.println("Red: " + red + " " + "Green: " + green + " " + "Blue: " + blue);

            String hexColor = String.format("#%02X%02X%02X", red, green, blue);

            System.out.println("Success\n");
            System.out.println("Yakalanan HEX: " + hexColor);

        } catch (Exception e) {

            System.err.println("Renk okunurken bir hata oluştu: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
