/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.burakyakan.colorbook;

import java.util.Random;
import java.awt.Color;

/**
 *
 * @author burak
 */
public class RandomColorGiver {
    
    public void GiveRandomColor() {
        
        Random random = new Random();
        
        int r = random.nextInt(256);
        int g = random.nextInt(256);
        int b = random.nextInt(256);
        
        Color randomColor = new Color(r, g, b);
        
        String hexColor = String.format("#%02X%02X%02X", r, g, b);
        
        System.out.println("Color in RGB: " + r + " , " + g + " , " + b);
        System.out.println("Color in Hex: " + hexColor);
        
        
        
    }
    
}
