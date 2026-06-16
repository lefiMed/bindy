package com.diora.bindy.style;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class Labels extends Style {

    public Label label;
    public Label.LabelStyle style;
    public Proprietes proprietes;
    private PropValue font, fontColor, background;

    public Labels(SkinScreen skinScreen) {
        super(skinScreen, "label");
        this.nameClassStyle = Label.LabelStyle.class.getName();
    }

    @Override
    public void initListener() {
        this.label = get(Label.class,"label_test");
        this.style = label.getStyle();

        font = selectFont("font", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.font = name;
            }

            @Override
            public void onDelete() {
                proprietes.font = null;
                style.font = sc.getUtils().bitmapFont;
            }

            @Override
            public void onStyle() {
                if(proprietes.font == null) {
                    style.font = sc.getUtils().bitmapFont;
                    return;
                }
                style.font = getbitmap(proprietes.font);
            }

            @Override
            public void onUi() {
                font.setText(proprietes.font);
            }
        });
        fontColor = selectColor("fontColor", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.fontColor = name;
                style.fontColor = getColor(name);
            }

            @Override
            public void onDelete() {
                proprietes.fontColor = null;
                style.fontColor = null;
            }

            @Override
            public void onStyle() {
                style.fontColor = getColor(proprietes.fontColor);
            }

            @Override
            public void onUi() {
                fontColor.setText(proprietes.fontColor);
            }
        });
        background = selectDrawable("background", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.background = name;
                style.background = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.background = null;
                style.background = null;
            }

            @Override
            public void onStyle() {
                style.background = getDrawable(proprietes.background);
            }

            @Override
            public void onUi() {
                background.setText(proprietes.background);
            }
        });
    }

    @Override
    public Actor getTestActor() {
        return label;
    }

    @Override
    public void refrech() {

    }

    @Override
    public void onProprieteChange() {
        proprietes = (Proprietes) proprieteStyle;
    }

    @Override
    public void testStyle() {
        label.setStyle(style);
    }

    @Override
    public Propriete createProp() {
        return new Proprietes();
    }

    @Override
    public Propriete createProp(JsonObject jsonObject) {
        return skinScreen.gson.fromJson(jsonObject, Proprietes.class);
    }

    public class Proprietes extends Propriete {
        public String font;
        public String fontColor;
        public String background;

        @Override
        public JsonObject toJsonObject(Gson gson) {
            if(font == null) return null;
            return gson.toJsonTree(this).getAsJsonObject();
        }

    }

}



