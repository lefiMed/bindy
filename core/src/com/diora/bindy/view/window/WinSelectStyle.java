package com.diora.bindy.view.window;

import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.List;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.diora.core.animation.action.Equation;
import com.diora.core.animation.tweens.Tween;
import com.diora.core.animation.tweens.TweenEquation;
import com.diora.bindy.game.utils.Select;
import com.diora.bindy.game.utils.TouchDownEvent;
import com.diora.bindy.style.Style;
import com.diora.bindy.view.screen.SkinScreen;

import com.diora.core.view.screens.GameScreen;
import com.diora.core.view.window.Window;

public class WinSelectStyle extends Window {

    public WinSelectStyle(GameScreen gameScreen, Style style, Select select) {
        super(gameScreen, "w_select_style");
        get(ScrollPane.class, "scroll").fire(new TouchDownEvent());
        SkinScreen skinScreen = ((SkinScreen) gameScreen);
        Table table = get(Table.class, "tab");
        get(Label.class, "styleName").setText(style.name);
        addListener("close", () -> hide(null));
        //refrech()

        List<String> list = get(List.class, "actorsList");
        list.setItems(style.nameStyles);
        list.addListener(new ClickListener(){
            @Override
            public void clicked(InputEvent event, float x, float y) {
                hide(() -> select.onSelect(list.getSelected()));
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