package com.diora.bindy.style;


import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.util.Iterator;

import com.diora.core.stage.actor.ButtonImage;
import com.diora.core.stage.actor.ChangeValue;

public class Colors extends Style {

    public ButtonImage button;
    public Color color;
    private Proprietes propColor;

    private ChangeValue r, g, b, a;

    public Colors(SkinScreen skinScreen) {
        super(skinScreen, "color");
        this.nameClassStyle = com.badlogic.gdx.graphics.Color.class.getName();
    }

    @Override
    public void initListener() {
        this.button = get(ButtonImage.class,"color_test");
        this.color = button.getColor();
        //refrech();
        r = selectValue("r", new Change() {
            @Override
            public void onChange(float f) {
                propColor.color.r = f;
                color.r = f;
            }

            @Override
            public void onStyle() {
                color.r = propColor.color.r;
            }

            @Override
            public void onUi() {
                r.setValue(propColor.color.r);
            }
        });
        g = selectValue("g", new Change() {
            @Override
            public void onChange(float f) {
                propColor.color.g = f;
                color.g = f;
            }

            @Override
            public void onStyle() {
                color.g = propColor.color.g;
            }

            @Override
            public void onUi() {
                g.setValue(propColor.color.g);
            }
        });
        b = selectValue("b", new Change() {
            @Override
            public void onChange(float f) {
                propColor.color.b = f;
                color.b = f;
            }

            @Override
            public void onStyle() {
                color.b = propColor.color.b;
            }

            @Override
            public void onUi() {
                b.setValue(propColor.color.b);
            }
        });
        a = selectValue("a", new Change() {
            @Override
            public void onChange(float f) {
                propColor.color.a = f;
                color.a = f;
            }

            @Override
            public void onStyle() {
                color.a = propColor.color.a;
            }

            @Override
            public void onUi() {
                a.setValue(propColor.color.a);
            }
        });
    }

    @Override
    public Actor getTestActor() {
        return button;
    }

    @Override
    public void refrech() {
        clearStyle();
        TiledMap map = new TmxMapLoader().load(skinScreen.colorTmxPath.getPath());
        Iterator<String> keys = map.getProperties().getKeys();
        Iterator<Object> values = map.getProperties().getValues();
        while (values.hasNext()) {
            Object object = values.next();
            String name = keys.next();
            if (object instanceof com.badlogic.gdx.graphics.Color) {
                nameStyles.add(name);
                styles.add(new Proprietes((Color) object));
            }
        }
        map.dispose();
    }

    @Override
    public void testStyle() {
        button.setColor(propColor.color);
    }

    @Override
    public Propriete createProp() {
        return new Proprietes();
    }

    @Override
    public Propriete createProp(JsonObject jsonObject) {
        return new Proprietes(skinScreen.gson.fromJson(jsonObject, Color.class));
    }

    @Override
    public void onProprieteChange() {
        propColor = (Proprietes) proprieteStyle;
    }

    public class Proprietes extends Propriete{
        public Color color;

        public Proprietes() {
            this.color = com.badlogic.gdx.graphics.Color.WHITE;
        }

        public Proprietes(com.badlogic.gdx.graphics.Color color) {
            this.color = color;
        }

        @Override
        public JsonObject toJsonObject(Gson gson) {
            return gson.toJsonTree(color).getAsJsonObject();
        }

    }

}
