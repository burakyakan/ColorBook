/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.burakyakan.colorbook;

import java.awt.Color;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.Robot;

public class Main {

    public static void main(String[] args) {
        
        PixelColorPicker colorPicker = new PixelColorPicker();
        
        RandomColorGiver randomColor = new RandomColorGiver();
        
        //colorPicker.PickColor();
        
        randomColor.GiveRandomColor();
    }
}
