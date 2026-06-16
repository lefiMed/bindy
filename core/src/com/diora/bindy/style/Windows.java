package com.diora.bindy.style;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Window;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class Windows extends Style {

    public Window window;
    public Window.WindowStyle style;
    public Proprietes proprietes;
    private PropValue background, titleFont, titleFontColor, stageBackground;

    public Windows(SkinScreen skinScreen) {
        super(skinScreen, "window");
        this.nameClassStyle = Window.WindowStyle.class.getName();
    }

    @Override
    public void initListener() {
        this.window = get(Window.class,"window_test");
        this.style = window.getStyle();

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
        titleFont = selectFont("titleFont", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.titleFont = name;
            }

            @Override
            public void onDelete() {
                proprietes.titleFont = null;
                style.titleFont = sc.getUtils().bitmapFont;
            }

            @Override
            public void onStyle() {
                if(proprietes.titleFont == null) {
                    style.titleFont = sc.getUtils().bitmapFont;
                    return;
                }
                style.titleFont = getbitmap(proprietes.titleFont);
            }

            @Override
            public void onUi() {
                titleFont.setText(proprietes.titleFont);
            }
        });
        titleFontColor = selectColor("titleFontColor", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.titleFontColor = name;
                style.titleFontColor = getColor(name);
            }

            @Override
            public void onDelete() {
                proprietes.titleFontColor = null;
                style.titleFontColor = null;
            }

            @Override
            public void onStyle() {
                style.titleFontColor = getColor(proprietes.titleFontColor);
            }

            @Override
            public void onUi() {
                titleFontColor.setText(proprietes.titleFontColor);
            }
        });
        stageBackground = selectDrawable("stageBackground", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.stageBackground = name;
                style.stageBackground = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.stageBackground = null;
                style.stageBackground = null;
            }

            @Override
            public void onStyle() {
                style.stageBackground = getDrawable(proprietes.stageBackground);
            }

            @Override
            public void onUi() {
                stageBackground.setText(proprietes.stageBackground);
            }
        });
    }

    @Override
    public Actor getTestActor() {
        return window;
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
        window.setStyle(style);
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
        public String background, titleFont, titleFontColor, stageBackground;

        @Override
        public JsonObject toJsonObject(Gson gson) {
            return gson.toJsonTree(this).getAsJsonObject();
        }

    }

}


