package com.diora.bindy.style;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ProgressBar;
import com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class ProgressBars extends Style {

    public ProgressBar progressBar;
    public ProgressBar.ProgressBarStyle style;
    public Proprietes proprietes;
    private PropValue background, disabledBackground, knob, disabledKnob,
            knobBefore, knobAfter, disabledKnobBefore, disabledKnobAfter;

    public ProgressBars(SkinScreen skinScreen) {
        super(skinScreen, "progressBar");
        this.nameClassStyle = ProgressBar.ProgressBarStyle.class.getName();
    }

    @Override
    public void initListener() {
        this.progressBar = get(ProgressBar.class,"progressBar_test");
        this.style = progressBar.getStyle();
        progressBar.setValue(50.0f);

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
                if(proprietes.background == null){
                    style.background = new BaseDrawable();
                    return;
                }
                style.background = getDrawable(proprietes.background);
            }

            @Override
            public void onUi() {
                background.setText(proprietes.background);
            }
        });
        disabledBackground = selectDrawable("disabledBackground", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.disabledBackground = name;
                style.disabledBackground = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.disabledBackground = null;
                style.disabledBackground = null;
            }

            @Override
            public void onStyle() {
                style.disabledBackground = getDrawable(proprietes.disabledBackground);
            }

            @Override
            public void onUi() {
                disabledBackground.setText(proprietes.disabledBackground);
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
        disabledKnob = selectDrawable("disabledKnob", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.disabledKnob = name;
                style.disabledKnob = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.disabledKnob = null;
                style.disabledKnob = null;
            }

            @Override
            public void onStyle() {
                style.disabledKnob = getDrawable(proprietes.disabledKnob);
            }

            @Override
            public void onUi() {
                disabledKnob.setText(proprietes.disabledKnob);
            }
        });
        knobBefore = selectDrawable("knobBefore", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.knobBefore = name;
                style.knobBefore = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.knobBefore = null;
                style.knobBefore = null;
            }

            @Override
            public void onStyle() {
                style.knobBefore = getDrawable(proprietes.knobBefore);
            }

            @Override
            public void onUi() {
                knobBefore.setText(proprietes.knobBefore);
            }
        });
        knobAfter = selectDrawable("knobAfter", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.knobAfter = name;
                style.knobAfter = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.knobAfter = null;
                style.knobAfter = null;
            }

            @Override
            public void onStyle() {
                style.knobAfter = getDrawable(proprietes.knobAfter);
            }

            @Override
            public void onUi() {
                knobAfter.setText(proprietes.knobAfter);
            }
        });
        disabledKnobBefore = selectDrawable("disabledKnobBefore", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.disabledKnobBefore = name;
                style.disabledKnobBefore = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.disabledKnobBefore = null;
                style.disabledKnobBefore = null;
            }

            @Override
            public void onStyle() {
                style.disabledKnobBefore = getDrawable(proprietes.disabledKnobBefore);
            }

            @Override
            public void onUi() {
                disabledKnobBefore.setText(proprietes.disabledKnobBefore);
            }
        });
        disabledKnobAfter = selectDrawable("disabledKnobAfter", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.disabledKnobAfter = name;
                style.disabledKnobAfter = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.disabledKnobAfter = null;
                style.disabledKnobAfter = null;
            }

            @Override
            public void onStyle() {
                style.disabledKnobAfter = getDrawable(proprietes.disabledKnobAfter);
            }

            @Override
            public void onUi() {
                disabledKnobAfter.setText(proprietes.disabledKnobAfter);
            }
        });
    }

    @Override
    public Actor getTestActor() {
        return progressBar;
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
        progressBar.setStyle(style);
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

        public String background, disabledBackground, knob, disabledKnob,
                knobBefore, knobAfter, disabledKnobBefore, disabledKnobAfter;

        @Override
        public JsonObject toJsonObject(Gson gson) {
            if(background == null) return null;
            return gson.toJsonTree(this).getAsJsonObject();
        }

    }

}


