package com.diora.bindy.view.window;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.utils.ArrayMap;
import com.diora.core.factory.model.Models;
import com.diora.core.factory.Deserialise;
import com.diora.bindy.utils.Globale;
import com.diora.bindy.view.fragment.ShowMsg;
import com.diora.bindy.view.screen.MenuScreen;
import com.diora.core.animation.action.Equation;
import com.diora.core.animation.tweens.Timeline;
import com.diora.core.animation.tweens.Tween;
import com.diora.core.animation.tweens.TweenEquation;
import com.diora.core.animation.tweens.accessors.ActorAccessor;
import com.diora.core.tool.Time;
import com.diora.core.view.window.Window;

import java.io.File;

public class WinSerielise extends Window {

    private TmxMapLoader tmxMapLoader;
    private FileHandle fileHandle;
    private ArrayMap<String, TiledMap> tmxMaps;

    public WinSerielise(MenuScreen menuScreen, FileHandle fileHandle) {
        super(menuScreen, "w_serielase", true);
        this.tmxMapLoader = new TmxMapLoader();
        this.tmxMaps = new ArrayMap<>();
        this.fileHandle = new FileHandle(fileHandle.path().concat(Globale.BODYS_PATH));
        Timeline.createSequence()
                .repeat(Tween.INFINITY, 0.2f)
                .push(Tween.to(sc.get("wait"), ActorAccessor.ROTATE,2).target(360))
                .start(sc.tweenManager);
        if(!fileHandle.exists()){
            this.hide();
            ShowMsg.error("body folder project ("+menuScreen.projectName+") dir not found");
        }else {
            fetchTmxFiles(this.fileHandle.file());
            tmxToModel();
        }

    }

    private void fetchTmxFiles(File fileDir){
        File[] listOfFont = fileDir.listFiles((file, s) -> s.endsWith(".tmx"));
        if(listOfFont == null){
            ShowMsg.error("no body model found");
            return;
        }
        for (File file : listOfFont) {
            FileHandle fileHandle = new FileHandle(file);
            String name =  fileHandle.nameWithoutExtension();
            TiledMap map = tmxMapLoader.load(file.getPath());
            tmxMaps.put(name, map);
        }
    }

    private void tmxToModel(){
        Models models = new Models(tmxMaps);
        models.serialise(fileHandle.path().concat("/models"));
        FileHandle file = new FileHandle(fileHandle.path().concat("/models"));
        new Deserialise(file, new Deserialise.Listener() {
            @Override
            public void onSuccess() {
                hide();
                ShowMsg.info("Done !");
                Globale.println("Deserialise success .");
            }

            @Override
            public void onFailed(String s) {
                hide();
                Globale.println("Deserialise failed :");
                Globale.println(s);
            }
        });
    }

    @Override
    protected void setupTween() {
        this.duration = 0.4f;
        this.reset();
        TweenEquation showEquation = Equation.e(Interpolation.smooth2);
        TweenEquation hideEquation = Equation.e(Interpolation.sineOut);
        this.showLine.push(Tween.to(this.group, 4, this.duration).ease(showEquation).target(1.0F)).push(Tween.to(this.group, 3, this.duration).ease(showEquation).target(this.currentScaleX, this.currentScaleY));
        this.hideLine.push(Tween.to(this.group, 4, 0.2f).ease(hideEquation).target(0.0F)).push(Tween.to(this.group, 3, 0.2f).ease(hideEquation).target(0.0F, 0.0F));
    }
}
