package com.diora.bindy.view.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Interpolation;
import com.diora.bindy.Bindy;
import com.diora.bindy.Bindy;

import com.diora.core.animation.transitions.type.ColorTransition;
import com.diora.core.graphgl.FullScreen;
import com.diora.core.tool.Percent;
import com.diora.core.view.screens.DioraScreen;

public class LoadingScreen extends FullScreen implements DioraScreen {

    private Texture logo,back;
    private Bindy game;
    private float x, y, w, h;
    private Percent alphaLogo,rotation;
    private boolean isFinshed,isPosted;

    public LoadingScreen(Bindy game) {
        super.batch = game.batch;
        this.game = game;
        logo = new Texture("ui/texture/logo.png");
        back = new Texture("ui/texture/back.png");
        alphaLogo = new Percent(0.2f);
        rotation = new Percent(0.3f);
    }

    private void bound(){
        w = h = Math.min(screenWidth, screenHeight) / 3.0f;
        x = (screenWidth-w)/2.0f;
        y = (screenHeight-h)/2.0f;
    }

    @Override
    public void show() {


    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.0f,0.0f,0.0f,0.0f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        game.batch.begin();
        alphaLogo.upadte(delta);
        game.batch.setColor(1,1,1, alphaLogo.getPercent());
        game.batch.draw(logo, x, y, w, h);
        if (alphaLogo.isComplete()){
            rotation.upadte(delta);
            game.batch.setColor(1,1,1, 1);
            batch.draw(back, x, y,w/2.0f, h/2.0f, w, h, 1.2f, 1.2f,rotation.getPercent() * -360.0f,
                    0, 0, back.getWidth(), back.getHeight(), false, true);
            if(!isPosted) {
                Gdx.app.postRunnable(() -> game.load());
                isPosted = true;
            }

            if(game.asset!=null && game.asset.isUpdated()){
                if(rotation.isComplete()&&!isFinshed) {
                    isFinshed = true;
                    Gdx.app.log("game","isComplete");
                    Gdx.app.postRunnable(() -> {
                        game.asset.finishLoading();
                        game.setScreen(new MenuScreen(game),new ColorTransition(Color.BLACK,Interpolation.smooth,1.4f,null));
                    });
                }
            }else{
                if(rotation.isComplete()){
                    rotation.reset();
                }
            }
        }
        game.batch.end();
    }
;
    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        bound();
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void captureRender(float dt) {

    }

    @Override
    public void dispose() {
        logo.dispose();
        back.dispose();
    }

}
