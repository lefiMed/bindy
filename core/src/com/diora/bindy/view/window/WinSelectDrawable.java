package com.diora.bindy.view.window;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Array;
import com.diora.core.animation.action.Equation;
import com.diora.core.animation.tweens.Tween;
import com.diora.core.animation.tweens.TweenEquation;
import com.diora.core.animation.tweens.TweenEquations;
import com.diora.bindy.game.utils.Select;
import com.diora.bindy.game.utils.TouchDownEvent;
import com.diora.bindy.view.screen.SkinScreen;
import com.diora.core.view.screens.GameScreen;
import com.diora.core.view.window.Window;
import com.diora.core.stage.actor.ButtonImage;

public class WinSelectDrawable extends Window {

    private ScrollPane scrollPane;

    public WinSelectDrawable(GameScreen gameScreen, Select select) {
        super(gameScreen, "w_select_drawable");
        SkinScreen skinScreen = ((SkinScreen) gameScreen);
        scrollPane = get(ScrollPane.class, "scroll");
        scrollPane.fire(new TouchDownEvent());
        Gdx.app.postRunnable(()->{
            scrollPane.setScrollPercentY(skinScreen.scrollDrawablePercent);
            scrollPane.updateVisualScroll();
        });

        Table table = get(Table.class,"tab");
        addListener("close", () -> hide(()->{
            skinScreen.scrollDrawablePercent = scrollPane.getScrollPercentY();
        }));

        //refrech

        Array<TextureAtlas.AtlasRegion> regions = skinScreen.atlas.getRegions();
        for (int i = 0; i < regions.size; i++) {
            ButtonImage ButtonImage = sc.createActor(ButtonImage.class,"drawable_cover","hi"+i, map);
            ButtonImage.setRegion(regions.get(i));
            Label name = sc.createActor(Label.class,"drawable_name","hip"+i, map);
            name.setText(regions.get(i).name);
            sc.addListener(ButtonImage, () -> hide(()->{
                skinScreen.scrollDrawablePercent = scrollPane.getScrollPercentY();
                select.onSelect(name.getText().toString());
            }));

            Table groupe = new Table();
            groupe.setTransform(true);
            groupe.setSize(ButtonImage.getWidth(), ButtonImage.getHeight());
            groupe.add(ButtonImage).size(ButtonImage.getWidth(), ButtonImage.getHeight());
            groupe.row();
            groupe.add(name).size(name.getWidth(), name.getHeight()).pad(5);
            table.add(groupe).size(groupe.getWidth(), groupe.getHeight()).pad(30);
            table.pack();
            if((i+1)%6 == 0) table.row();
        }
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
