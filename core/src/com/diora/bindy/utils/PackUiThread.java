package com.diora.bindy.utils;

import com.badlogic.gdx.Gdx;
import com.diora.bindy.texturepacker.TexturePacker;
import com.diora.bindy.view.fragment.ShowMsg;

public class PackUiThread extends Thread{

    private String input,output,fileName;
    private Runnable finalTask;

    PackUiThread() {

    }

    public PackUiThread(String nameProject) {
        this(nameProject, null);
    }

    public PackUiThread(String nameProject, Runnable finalTask) {
        this.finalTask = finalTask;
        this.input = Globale.PROJECTS_PATH+nameProject+"/.data."+nameProject.toLowerCase()+"/skin/ui";
        this.output = Globale.PROJECTS_PATH+nameProject+"/android/assets/ui";
        this.fileName = "ui";
    }

    @Override
    public void run() {
        Globale.isUiPacking = true;
        TexturePacker.process(input,output,fileName);
        Globale.isUiPacking = false;
        Gdx.app.postRunnable(()-> ShowMsg.msg("Ui Packed successfully"));
        if(finalTask!=null){
            Gdx.app.postRunnable(finalTask);
        }
    }
}
