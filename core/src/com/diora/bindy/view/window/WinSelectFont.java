package com.diora.bindy.view.window;

import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.diora.core.animation.action.Equation;
import com.diora.core.animation.tweens.Tween;
import com.diora.core.animation.tweens.TweenEquation;
import com.diora.bindy.game.utils.Select;
import com.diora.bindy.game.utils.TouchDownEvent;
import com.diora.bindy.style.Fonts;
import com.diora.bindy.view.screen.SkinScreen;

import com.diora.core.view.screens.GameScreen;
import com.diora.core.view.window.Window;

public class WinSelectFont extends Window {


    public WinSelectFont(GameScreen gameScreen, Select select) {
        super(gameScreen, "w_select_font",true);
        get(ScrollPane.class, "scroll").fire(new TouchDownEvent());
        SkinScreen skinScreen = ((SkinScreen) gameScreen);
        Table table = get(Table.class, "tab");
        addListener("close", () -> hide(null));
        table.setTransform(true);
        //refrech()

        for (int i = 0; i < skinScreen.fonts.nameStyles.size; i++) {
            Fonts.Proprietes propStyle = ((Fonts.Proprietes) skinScreen.fonts.styles.get(i));
            String name = skinScreen.fonts.nameStyles.get(i);

            Label labelName = sc.createActor(Label.class, "font_name","lblnid"+i, map);
            labelName.setText(name);
            Label label = sc.createActor(Label.class, "font_cover","lblcid"+i, map);
            Label.LabelStyle newStyle = new Label.LabelStyle();
            newStyle.font = propStyle.bitmapFont;
            newStyle.fontColor = label.getStyle().fontColor;
            newStyle.background = label.getStyle().background;
            label.setStyle(newStyle);
            sc.addListener(label, () -> hide(()->select.onSelect(name)));

            Group group = new Group();
            group.setBounds(0,0,label.getWidth(),labelName.getHeight()+label.getHeight()+20);
            group.setTransform(false);
            group.addActor(label);
            group.addActor(labelName);
            table.add(group).size(group.getWidth(),group.getHeight()).padTop(30.0f);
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