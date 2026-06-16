package com.diora.bindy.utils;

import com.diora.bindy.Bindy;
import com.diora.bindy.view.fragment.FragLog;

public class Globale {

    public static volatile Bindy game;
    public static boolean isUiPacking;
    public static boolean isSpritePacking;
    public static FragLog fragLog;
    public final static String PROJECTS_PATH = "M:/Projects/";
    public final static String BODYS_PATH = "/android/assets/tmx/body";

    public static void print(String s){
        if(fragLog!=null){
            fragLog.print(s);
        }
    }

    public static void println(String s){
        if(fragLog!=null){
            fragLog.println(s);
        }
    }
}
