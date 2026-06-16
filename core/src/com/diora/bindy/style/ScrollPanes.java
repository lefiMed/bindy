package com.diora.bindy.style;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class ScrollPanes extends Style {

    public ScrollPane scrollPane;
    public ScrollPane.ScrollPaneStyle style;
    public Proprietes proprietes;
    private PropValue background, corner, hScroll, hScrollKnob, vScroll, vScrollKnob;;

    public ScrollPanes(SkinScreen skinScreen) {
        super(skinScreen, "scrollPane");
        this.nameClassStyle = ScrollPane.ScrollPaneStyle.class.getName();
    }

    @Override
    public void initListener() {
        this.scrollPane = get(ScrollPane.class, "scrollPane_test");
        this.style = scrollPane.getStyle();
        scrollPane.setFadeScrollBars(false);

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
        corner = selectDrawable("corner", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.corner = name;
                style.corner = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.corner = null;
                style.corner = null;
            }

            @Override
            public void onStyle() {
                style.corner = getDrawable(proprietes.corner);
            }

            @Override
            public void onUi() {
                corner.setText(proprietes.corner);
            }
        });
        hScroll = selectDrawable("hScroll", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.hScroll = name;
                style.hScroll = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.hScroll = null;
                style.hScroll = null;
            }

            @Override
            public void onStyle() {
                style.hScroll = getDrawable(proprietes.hScroll);
            }

            @Override
            public void onUi() {
                hScroll.setText(proprietes.hScroll);
            }
        });
        hScrollKnob = selectDrawable("hScrollKnob", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.hScrollKnob = name;
                style.hScrollKnob = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.hScrollKnob = null;
                style.hScrollKnob = null;
            }

            @Override
            public void onStyle() {
                style.hScrollKnob = getDrawable(proprietes.hScrollKnob);
            }

            @Override
            public void onUi() {
                hScrollKnob.setText(proprietes.hScrollKnob);
            }
        });
        vScroll = selectDrawable("vScroll", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.vScroll = name;
                style.vScroll = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.vScroll = null;
                style.vScroll = null;
            }

            @Override
            public void onStyle() {
                style.vScroll = getDrawable(proprietes.vScroll);
            }

            @Override
            public void onUi() {
                vScroll.setText(proprietes.vScroll);
            }
        });
        vScrollKnob = selectDrawable("vScrollKnob", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.vScrollKnob = name;
                style.vScrollKnob = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.vScrollKnob = null;
                style.vScrollKnob = null;
            }

            @Override
            public void onStyle() {
                style.vScrollKnob = getDrawable(proprietes.vScrollKnob);
            }

            @Override
            public void onUi() {
                vScrollKnob.setText(proprietes.vScrollKnob);
            }
        });
    }

    @Override
    public Actor getTestActor() {
        return scrollPane;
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
        scrollPane.setStyle(style);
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
        public String background, corner, hScroll, hScrollKnob, vScroll, vScrollKnob;

        @Override
        public JsonObject toJsonObject(Gson gson) {
            return gson.toJsonTree(this).getAsJsonObject();
        }

    }
}
