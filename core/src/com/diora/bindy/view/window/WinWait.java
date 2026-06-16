package com.diora.bindy.view.window;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Interpolation;
import com.diora.core.animation.action.Equation;
import com.diora.core.animation.tweens.Timeline;
import com.diora.core.animation.tweens.Tween;
import com.diora.core.animation.tweens.TweenEquation;
import com.diora.core.animation.tweens.accessors.ActorAccessor;
import com.diora.core.view.window.Window;
import com.diora.bindy.view.screen.SkinScreen;

public class WinWait extends Window {

    private Runnable task;

    public WinWait(SkinScreen skinScreen, Runnable task) {
        super(skinScreen,"w_wait");
        this.task = task;
        addListener("ok", this::hide);
        Timeline.createSequence()
                .repeat(Tween.INFINITY, 0.2f)
                .push(Tween.to(sc.get("wait"), ActorAccessor.ROTATE,2).target(360))
                .start(sc.tweenManager);

    }

    @Override
    protected void show(Runnable runnable) {
        super.show(task);
    }

    @Override
    public void hide(Runnable runnable) {
        super.hide(runnable);
        Gdx.app.log("","hide win wait");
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
