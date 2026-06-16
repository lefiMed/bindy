package com.diora.bindy.view.fragment;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.diora.core.animation.tweens.BaseTween;
import com.diora.core.animation.tweens.Timeline;
import com.diora.core.animation.tweens.Tween;
import com.diora.core.animation.tweens.TweenCallback;
import com.diora.core.animation.tweens.TweenEquations;
import com.diora.core.animation.tweens.accessors.ActorAccessor;
import com.diora.core.view.fragment.Fragment;
import com.diora.bindy.utils.Globale;

public class ShowMsg extends Fragment {

    private float duration = 2.5f;
    private Label label;

    public ShowMsg() {
        super(Globale.game.getGameScreen(), "show_msg", true);
        float x = (sc.screenStage.screenWidth-group.getWidth())/2;
        group.setTransform(true);
        group.setPosition(x, - group.getHeight());
        label = get(Label.class,"msg");
    }

    private void show(String msg){
        Gdx.app.log("","start shwow msg");
        label.setText(msg);
        Timeline.createSequence()
                .push(Tween.to(group, ActorAccessor.POS_Y,0.5f).target(0).ease(TweenEquations.easeOutExpo))
                .pushPause(duration)
                .push(Tween.to(group, ActorAccessor.POS_Y,0.5f).target(-group.getHeight()).ease(TweenEquations.easeInExpo))
                .setCallback(new TweenCallback() {
                    @Override
                    public void onEvent(int i, BaseTween<?> baseTween) {
                        dispose();
                        Gdx.app.log("","dispose show msg");
                    }

                }).start(sc.tweenManager);
    }

    public static void info(String msg){
        ShowMsg showMsg = new ShowMsg();
        showMsg.label.setColor(Color.BLUE);
        showMsg.show(msg);
        Globale.println(msg);
    }

    public static void msg(String msg){
        ShowMsg showMsg = new ShowMsg();
        showMsg.label.setColor(Color.GREEN);
        showMsg.show(msg);
        Globale.println(msg);
    }
    public static void error(String msg){
        ShowMsg showMsg = new ShowMsg();
        showMsg.label.setColor(Color.RED);
        showMsg.show(msg);
        Globale.println(msg);
    }
}
