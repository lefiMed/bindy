package com.diora.bindy.game.utils;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;

import com.diora.core.game.utils.AssetLoader;


public class Loader implements AssetLoader {

    @Override
    public void onLoad(AssetManager assetManager) {
        //manger.load("music/debut.ogg", Music.class);
        assetManager.load("music/00001.wav", Music.class);
        assetManager.load("music/00002.wav", Music.class);
        assetManager.load("music/00003.wav", Music.class);
        assetManager.load("music/00004.wav", Music.class);
        assetManager.load("music/00005.wav", Music.class);
        assetManager.load("music/00006.wav", Music.class);

        assetManager.load("ui/ui.atlas", TextureAtlas.class);
        assetManager.load("ui/sprite.atlas", TextureAtlas.class);
    }
}
