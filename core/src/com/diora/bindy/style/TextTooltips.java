package com.diora.bindy.style;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextTooltip;
import com.diora.bindy.ui.PropValue;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.diora.bindy.view.screen.SkinScreen;
import com.diora.core.stage.actor.ChangeValue;

public class TextTooltips extends Style {

    public TextTooltip textTooltip;
    public TextTooltip.TextTooltipStyle style;
    public Proprietes proprietes;
    private PropValue label, background;
    public ChangeValue wrapWidth;

    public TextTooltips(SkinScreen skinScreen) {
        super(skinScreen, "textTooltip");
        this.nameClassStyle = TextTooltip.TextTooltipStyle.class.getName();
    }

    @Override
    public void initListener() {
        this.textTooltip = sc.getToolTip("textTooltip_test");
        style = new TextTooltip.TextTooltipStyle();
        style.label =  textTooltip.getActor().getStyle();
        style.background = textTooltip.getContainer().getBackground();
        style.wrapWidth = textTooltip.getContainer().getMaxWidth();
        testStyle();

        label = selectStyle("label",skinScreen.labels, new Action() {
            @Override
            public void onSet(String name) {
                proprietes.label = name;
                int index = skinScreen.labels.nameStyles.indexOf(name, true);

                skinScreen.labels.toStyle(skinScreen.labels.styles.get(index));
                style.label = skinScreen.labels.style;
            }

            @Override
            public void onDelete() {
                proprietes.label = null;
                style.label = new Label.LabelStyle(sc.getUtils().bitmapFont, Color.BLACK);
            }

            @Override
            public void onStyle() {
                int index = skinScreen.labels.nameStyles.indexOf(proprietes.label, true);
                if(proprietes.label == null || index == -1) {
                    style.label = new Label.LabelStyle(sc.getUtils().bitmapFont, Color.BLACK);
                    return;
                }
                skinScreen.labels.toStyle(skinScreen.labels.styles.get(index));
                style.label = skinScreen.labels.style;
            }

            @Override
            public void onUi() {
                label.setText(proprietes.label);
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
        wrapWidth = selectValue("wrapWidth", new Change() {
            @Override
            public void onChange(float f) {
                proprietes.wrapWidth = f;
                style.wrapWidth = f;
            }

            @Override
            public void onDelete() {
                proprietes.wrapWidth = null;
                style.wrapWidth = 0.0f;
            }

            @Override
            public void onStyle() {
                style.wrapWidth = toFloat(proprietes.wrapWidth);
            }

            @Override
            public void onUi() {
                wrapWidth.setValue(proprietes.wrapWidth);
            }
        });
    }

    @Override
    public Actor getTestActor() {
        return textTooltip.getActor();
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
        textTooltip.setStyle(style);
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

        public String label, background;
        public Float wrapWidth;

        @Override
        public JsonObject toJsonObject(Gson gson) {
            if (label == null) return null;
            return gson.toJsonTree(this).getAsJsonObject();
        }

    }
}
