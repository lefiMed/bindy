package com.diora.bindy.view.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.SelectBox;

import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.diora.bindy.game.utils.Final;
import com.diora.bindy.view.window.WinSerielise;
import com.diora.core.ui.Skin;
import com.diora.bindy.Bindy;
import com.diora.bindy.ui.CommunUi;

import com.diora.core.Game;
import com.diora.core.animation.transitions.type.AnimTransition;
import com.diora.core.animation.transitions.type.ColorTransition;
import com.diora.core.view.screens.Menu;
import com.diora.bindy.utils.Globale;
import com.diora.bindy.utils.NameCallBack;
import com.diora.bindy.utils.PackSpriteThread;
import com.diora.bindy.utils.PackUiThread;
import com.diora.bindy.utils.ProjectList;
import com.diora.bindy.view.fragment.ShowMsg;
import com.diora.bindy.view.fragment.FragLog;
import com.diora.bindy.view.window.WinName;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class MenuScreen extends Menu {

    public Gson gson;
    FileHandle saveProject;
    ProjectList projectList;
    public SelectBox<String> selectBox;
    public String projectName;
    private TextField ppm;

    public MenuScreen(Game game){
        super(game);
        ppm = sc.get(TextField.class,"ppm");
        this.gson = new GsonBuilder().disableHtmlEscaping().setPrettyPrinting().create();
        saveProject = Gdx.files.absolute("M:/diora/projects.json");
        Globale.fragLog = new FragLog(this);
        if(saveProject.exists())
        projectList = gson.fromJson(saveProject.reader(), ProjectList.class);
        else
            projectList = new ProjectList();
        if(Globale.game == null){
            Globale.game = ((Bindy) game);
        }
        this.selectBox = sc.get(SelectBox.class,"selectBox_test");
        selectProject(false);
        selectBox.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                projectName = selectBox.getSelected();
                projectList.selected = selectBox.getSelectedIndex();
                saveProject.writeString(gson.toJson(projectList),false);
                Gdx.app.log("","changed selectbox"+event);
            }
        });

        if(projectList!=null &&!projectList.projects.isEmpty())
            //TOdo
        new CommunUi(sc).rate().share();
        //sc.addListener("play", () -> game.animScreen(new PlayScreen(new Alone())));
        sc.addListener("skin", () -> game.setScreen(new SkinScreen(game,"Bindy")));

        sc.addListener("add", () -> {
            new WinName(this, new NameCallBack() {
                @Override
                public String titleName() {
                    return "Name new project";
                }

                @Override
                public String inputName() {
                    return "name project";
                }

                @Override
                public void onName(String name) {
                    if(projectList.add(name)){
                        selectProject(true);
                    }
                }
            });
        });

        sc.addListener("del", () -> {
            if(projectList.remove(selectBox.getSelected())){
                selectProject(true);
            }


        });

        sc.addListener("ok", () -> {
            Final.PPM = Float.parseFloat(ppm.getText());
            Game.GAME.ppm = Final.PPM;
            if(projectList.selected>=0 && projectList.projects.size>0) {
                FileHandle project = new FileHandle(Globale.PROJECTS_PATH+projectName);
                if(project.exists())
                    new WinSerielise(this, project);
                else
                    ShowMsg.error("project ("+projectName+") dir not found");
            }
            else
                ShowMsg.error("no project selected (add new project)");
        });
        sc.addListener("drawable", () -> game.setScreen(new DrawableScreen(game, projectName)));
        sc.addListener("font", () -> game.setScreen(new FontScreen(game, projectName)));
        sc.addListener("color", () -> game.setScreen(new ColorScreen(game, projectName)));

        //TexturePacker.process(Globale.PROJECTS_PATH+nameProject+"/.data."+nameProject.toLowerCase()+"/skin/ui",,);
        sc.addListener("pack_ui", () ->{ if(!Globale.isUiPacking) new PackUiThread(projectName).start(); });
        sc.addListener("pack_sprite", () ->{ if(!Globale.isSpritePacking) new PackSpriteThread(projectName).start(); });
        sc.addListener("copy_font", ()->copyFont(projectName));
        sc.addListener("copy_png", ()->copyPngsFont(projectName));

        sc.addListener("update_skin", ()->{
            game.asset.skin = new Skin(Gdx.files.internal("ui/ui.json"), game.asset.getAtlas("ui"));
        });
        //sc.stage.setDebugAll(true);
        //sc.screenStage.setDebugAll(true);
        sc.pop("play");
    }

    @Override
    protected void updateGlobalPrefs() {

    }

    private void selectProject(boolean save){
        if(save)
            saveProject.writeString(gson.toJson(projectList),false);
        selectBox.setItems(projectList.projects);
        if(projectList.projects.size>0 && projectList.selected>=0) {
            selectBox.setSelectedIndex(projectList.selected);
            projectName = selectBox.getSelected();
        }
    }

    private void copyFont(String nameProject){
        //this.colorTmxPath = new File(Globale.PROJECTS_PATH+nameProject+"/.data."+nameProject.toLowerCase()+"/skin/colors.tmx");
        FileHandle fontDir, assetDir;
        fontDir = new FileHandle(Globale.PROJECTS_PATH+nameProject+"/.data."+nameProject.toLowerCase()+"/skin/font");
        assetDir = new FileHandle(Globale.PROJECTS_PATH+nameProject+"/android/assets/ui");

        File[] listOfFont = fontDir.file().listFiles((file, s) -> s.endsWith(".fnt"));
        if(listOfFont == null) return;
        for (File file : listOfFont) {
            File newFile = new File(assetDir.file(), file.getName());
            try {
                FileInputStream fIn = new FileInputStream(file);
                FileOutputStream fOut = new FileOutputStream(newFile);
                fOut.getChannel().transferFrom(fIn.getChannel(),0,fIn.getChannel().size());
                fIn.close();
                fOut.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        ShowMsg.msg("fonts copied successfully");
    }

    private void copyPngsFont(String nameProject){
        //this.colorTmxPath = new File(Globale.PROJECTS_PATH+nameProject+"/.data."+nameProject.toLowerCase()+"/skin/colors.tmx");
        FileHandle fontDir, uiDir,pngDir;
        fontDir = new FileHandle(Globale.PROJECTS_PATH+nameProject+"/.data."+nameProject.toLowerCase()+"/skin/font");
        uiDir = new FileHandle(Globale.PROJECTS_PATH+nameProject+"/.data."+nameProject.toLowerCase()+"/skin/ui");
        pngDir = new FileHandle(Globale.PROJECTS_PATH+nameProject+"/.data."+nameProject.toLowerCase()+"/skin/ui/");
/*
        if(!pngDir.exists()){
          pngDir.file().mkdir();
        } else {
            pngDir.emptyDirectory();
        }
        */
        File[] listOfFont = fontDir.file().listFiles((file, s) -> s.endsWith(".png"));
        if(listOfFont == null) return;
        for (File file : listOfFont) {
            File newFile = new File(pngDir.file(), file.getName());
            try {
                FileInputStream fIn = new FileInputStream(file);
                FileOutputStream fOut = new FileOutputStream(newFile);
                fOut.getChannel().transferFrom(fIn.getChannel(),0,fIn.getChannel().size());
                fIn.close();
                fOut.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        ShowMsg.msg("pngs copied successfully");

    }

    @Override
    public AnimTransition getTransition() {
        return new ColorTransition(Color.BLACK,Interpolation.circle,0.8f,null);
    }

    @Override
    public void show() {
        super.show();
        //dj.intMenuMusic();
    }
}
