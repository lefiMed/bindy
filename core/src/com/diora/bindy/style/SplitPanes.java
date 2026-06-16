package com.diora.bindy.style;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.SplitPane;
import com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class SplitPanes extends Style {

    public SplitPane splitPane;
    public SplitPane.SplitPaneStyle style;
    public Proprietes proprietes;
    private PropValue handle;

    public SplitPanes(SkinScreen skinScreen) {
        super(skinScreen, "splitPane");
        this.nameClassStyle = SplitPane.SplitPaneStyle.class.getName();
    }

    @Override
    public void initListener() {
        this.splitPane = get(SplitPane.class, "splitPane_test");
        this.style = splitPane.getStyle();

        handle = selectDrawable("handle", new Style.Action() {
            @Override
            public void onSet(String name) {
                proprietes.handle = name;
            }

            @Override
            public void onDelete() {
                proprietes.handle = null;
                style.handle = new BaseDrawable();
            }

            @Override
            public void onStyle() {
                if (proprietes.handle == null) {
                    style.handle = new BaseDrawable();
                    return;
                }
                style.handle = getDrawable(proprietes.handle);
            }

            @Override
            public void onUi() {
                handle.setText(proprietes.handle);
            }
        });
    }

    @Override
    public Actor getTestActor() {
        return splitPane;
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
        splitPane.setStyle(style);
    }

    @Override
    public Style.Propriete createProp() {
        return new Proprietes();
    }

    @Override
    public Style.Propriete createProp(JsonObject jsonObject) {
        return skinScreen.gson.fromJson(jsonObject, Proprietes.class);
    }

    public class Proprietes extends Style.Propriete {
        public String handle;

        @Override
        public JsonObject toJsonObject(Gson gson) {
            if (handle == null) return null;
            return gson.toJsonTree(this).getAsJsonObject();
        }

    }
}
