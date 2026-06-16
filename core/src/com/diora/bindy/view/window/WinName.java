package com.diora.bindy.view.window;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.diora.core.animation.action.Equation;
import com.diora.core.animation.tweens.Tween;
import com.diora.core.animation.tweens.TweenEquation;
import com.diora.core.view.screens.GameScreen;
import com.diora.bindy.game.utils.TouchDownEvent;
import com.diora.bindy.style.Colors;
import com.diora.bindy.style.Fonts;
import com.diora.bindy.style.Style;
import com.diora.bindy.utils.NameCallBack;
import com.diora.bindy.view.screen.SkinScreen;
import com.diora.core.view.window.Window;

public class WinName extends Window {

    private Runnable onHide;
    private TextField textField;

    public WinName(GameScreen gameScreen, NameCallBack nameCallBack) {
        super(gameScreen,"w_name");
        textField = get(TextField.class,"input");
        textField.fire(new TouchDownEvent());

        get(Label.class,"title").setText(nameCallBack.titleName());
        textField.setText(nameCallBack.inputName());
        onHide = () -> nameCallBack.onName(textField.getText());
        addListener("ok", () ->{hide(onHide);});
        addListener("cancel", () -> hide(null));
    }

    public void update(float dt) {
        if(Gdx.input.isKeyJustPressed(Input.Keys.ENTER)){
            hide(onHide);
        }else if(Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)){
            hide();
        }
    }

    @Override
    protected void show(Runnable runnable) {
        super.show(new Runnable() {
            @Override
            public void run() {
                textField.selectAll();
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
