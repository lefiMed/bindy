package com.diora.bindy.style;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Touchpad;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;


public class Touchpads extends Style {

    public Touchpad touchpad;
    public Touchpad.TouchpadStyle style;
    public Proprietes proprietes;
    private PropValue background, knob;

    public Touchpads(SkinScreen skinScreen) {
        super(skinScreen, "touchpad");
        this.nameClassStyle = Touchpad.TouchpadStyle.class.getName();
    }

    @Override
    public void initListener() {
        this.touchpad = get(Touchpad.class,"touchpad_test");
        this.style = touchpad.getStyle();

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
        knob = selectDrawable("knob", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.knob = name;
                style.knob = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.knob = null;
                style.knob = null;
            }

            @Override
            public void onStyle() {
                style.knob = getDrawable(proprietes.knob);
            }

            @Override
            public void onUi() {
                knob.setText(proprietes.knob);
            }
        });
    }

    @Override
    public Actor getTestActor() {
        return touchpad;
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
        touchpad.setStyle(style);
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
        public String background, knob;

        @Override
        public JsonObject toJsonObject(Gson gson) {
            return gson.toJsonTree(this).getAsJsonObject();
        }

    }

}
