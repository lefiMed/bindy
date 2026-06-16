package com.diora.bindy.view.window;

import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.diora.core.animation.action.Equation;
import com.diora.core.animation.tweens.Tween;
import com.diora.core.animation.tweens.TweenEquation;
import com.diora.core.animation.tweens.TweenEquations;
import com.diora.bindy.game.utils.Select;
import com.diora.bindy.game.utils.TouchDownEvent;
import com.diora.bindy.style.Colors;
import com.diora.bindy.view.screen.SkinScreen;

import com.diora.core.view.screens.GameScreen;
import com.diora.core.view.window.Window;
import com.diora.core.stage.actor.ButtonImage;


public class WinSelectColor extends Window {

    public WinSelectColor(GameScreen gameScreen, Select select) {
        super(gameScreen, "w_select_color");
        get(ScrollPane.class, "scroll").fire(new TouchDownEvent());
        SkinScreen skinScreen = ((SkinScreen) gameScreen);
        Table table = get(Table.class,"tab");
        table.center();
        addListener("close", () -> hide(null));
        //refrech()

        for (int i = 0; i < skinScreen.colors.nameStyles.size; i++) {
            Colors.Proprietes propColor = ((Colors.Proprietes) skinScreen.colors.styles.get(i));
            String name = skinScreen.colors.nameStyles.get(i);

            Image button = sc.createActor(Image.class,"color_cover","btncover"+i, map);
            button.setColor(propColor.color);
            Label labelName = sc.createActor(Label.class,"color_name","btncover"+i,map);
            labelName.setText(name);
            sc.addListener(button, () -> hide(()->select.onSelect(name)));

            Group group = new Group();
            group.setBounds(0,0,button.getWidth()+20,labelName.getHeight()+button.getHeight()+20);
            group.setTransform(false);
            group.addActor(button);
            group.addActor(labelName);
            table.add(group).size(group.getWidth(),group.getHeight()).padLeft(30.f);
            if(table.getChildren().size % 4 == 0)
                table.row();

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
