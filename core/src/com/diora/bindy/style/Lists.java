package com.diora.bindy.style;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.List;
import com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class Lists  extends Style {

    public List<String> list;
    public List.ListStyle style;
    public Proprietes proprietes;
    private PropValue font,
            fontColorSelected, fontColorUnselected,
            selection, down, over, background;

    public Lists(SkinScreen skinScreen) {
        super(skinScreen, "list");
        this.nameClassStyle = List.ListStyle.class.getName();
    }

    @Override
    public void initListener() {
        this.list = get(List.class, "list_test");
        this.style = list.getStyle();
        list.setItems("item1", "item2", "item3", "item4");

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
                if (proprietes.font == null) {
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
        fontColorSelected = selectColor("fontColorSelected", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.fontColorSelected = name;
                style.fontColorSelected = getColor(name);
            }

            @Override
            public void onDelete() {
                proprietes.fontColorSelected = null;
                style.fontColorSelected = Color.BLACK;
            }

            @Override
            public void onStyle() {
                if(proprietes.fontColorSelected == null){
                    style.fontColorSelected = Color.BLACK;
                    return;
                }
                style.fontColorSelected = getColor(proprietes.fontColorSelected);
            }

            @Override
            public void onUi() {
                fontColorSelected.setText(proprietes.fontColorSelected);
            }
        });
        fontColorUnselected = selectColor("fontColorUnselected", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.fontColorUnselected = name;
                style.fontColorUnselected = getColor(name);
            }

            @Override
            public void onDelete() {
                proprietes.fontColorUnselected = null;
                style.fontColorUnselected = Color.WHITE;
            }

            @Override
            public void onStyle() {
                if(proprietes.fontColorUnselected == null){
                    style.fontColorUnselected = Color.WHITE;
                    return;
                }
                style.fontColorUnselected = getColor(proprietes.fontColorUnselected);
            }

            @Override
            public void onUi() {
                fontColorUnselected.setText(proprietes.fontColorUnselected);
            }
        });

        selection = selectDrawable("selection", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.selection = name;
                style.selection = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.selection = null;
                style.selection = new BaseDrawable();
            }

            @Override
            public void onStyle() {
                if(proprietes.selection == null){
                    style.selection = new BaseDrawable();
                    return;
                }
                style.selection = getDrawable(proprietes.selection);
            }

            @Override
            public void onUi() {
                selection.setText(proprietes.selection);
            }
        });
        down = selectDrawable("down", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.down = name;
                style.down = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.down = null;
                style.down = null;
            }

            @Override
            public void onStyle() {
                style.down = getDrawable(proprietes.down);
            }

            @Override
            public void onUi() {
                down.setText(proprietes.down);
            }
        });
        over = selectDrawable("over", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.over = name;
                style.over = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.over = null;
                style.over = null;
            }

            @Override
            public void onStyle() {
                style.over = getDrawable(proprietes.over);
            }

            @Override
            public void onUi() {
                over.setText(proprietes.over);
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
        return list;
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
        list.setStyle(style);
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
        public String font,
                fontColorSelected, fontColorUnselected,
                selection, down, over, background;

        @Override
        public JsonObject toJsonObject(Gson gson) {
            if (font == null || fontColorSelected == null
                    || fontColorUnselected == null || selection == null)
                return null;
            return gson.toJsonTree(this).getAsJsonObject();
        }

    }
}
