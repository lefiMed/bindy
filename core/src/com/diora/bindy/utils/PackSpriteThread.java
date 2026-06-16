package com.diora.bindy.utils;

import com.badlogic.gdx.Gdx;
import com.diora.bindy.texturepacker.TexturePacker;
import com.diora.bindy.view.fragment.ShowMsg;

import java.io.StringReader;

public class PackSpriteThread extends Thread{

    private String input,output,fileName;
    private Runnable finalTask;

    public PackSpriteThread(String nameProject) {
        this(nameProject, null);
    }

    public PackSpriteThread(String nameProject, Runnable finalTask) {
        this.finalTask = finalTask;
        this.input = Globale.PROJECTS_PATH+nameProject+"/.data."+nameProject.toLowerCase()+"/skin/sprite";
        this.output = Globale.PROJECTS_PATH+nameProject+"/android/assets/ui";
        this.fileName = "sprite";
    }

    @Override
    public void run() {
        Globale.isSpritePacking = true;
        TexturePacker.process(input,output,fileName);
        Globale.isSpritePacking = false;
        Gdx.app.postRunnable(()-> ShowMsg.msg("Sprite Packed successfully"));
        if(finalTask!=null){
            Gdx.app.postRunnable(finalTask);
        }
    }
}
